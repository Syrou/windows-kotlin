@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.tabletpc

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(38)

typealias ALT_BREAKS = Int

const val ALT_BREAKS_SAME: Int = 0

const val ALT_BREAKS_UNIQUE: Int = 1

const val ALT_BREAKS_FULL: Int = 2

const val MICROSOFT_URL_EXPERIENCE_PROPERTY: String = "Microsoft TIP URL Experience"

const val MICROSOFT_TIP_NO_INSERT_BUTTON_PROPERTY: String = "Microsoft TIP No Insert Option"

const val MICROSOFT_TIP_COMBOBOXLIST_PROPERTY: String = "Microsoft TIP ComboBox List Window Identifier"

const val MICROSOFT_TIP_OPENING_MSG: String = "TabletInputPanelOpening"

const val SAFE_PARTIAL: UInt = 0x1u

const val BEST_COMPLETE: UInt = 0x2u

const val MAX_VENDORNAME: UInt = 0x20u

const val MAX_FRIENDLYNAME: UInt = 0x40u

const val MAX_LANGUAGES: UInt = 0x40u

const val CAC_FULL: UInt = 0x0u

const val CAC_PREFIX: UInt = 0x1u

const val CAC_RANDOM: UInt = 0x2u

const val ASYNC_RECO_INTERRUPTED: UInt = 0x1u

const val ASYNC_RECO_PROCESS_FAILED: UInt = 0x2u

const val ASYNC_RECO_ADDSTROKE_FAILED: UInt = 0x4u

const val ASYNC_RECO_SETCACMODE_FAILED: UInt = 0x8u

const val ASYNC_RECO_RESETCONTEXT_FAILED: UInt = 0x10u

const val ASYNC_RECO_SETGUIDE_FAILED: UInt = 0x20u

const val ASYNC_RECO_SETFLAGS_FAILED: UInt = 0x40u

const val ASYNC_RECO_SETFACTOID_FAILED: UInt = 0x80u

const val ASYNC_RECO_SETTEXTCONTEXT_FAILED: UInt = 0x100u

const val ASYNC_RECO_SETWORDLIST_FAILED: UInt = 0x200u

const val RF_DONTCARE: Int = 1

const val RF_OBJECT: Int = 2

const val RF_FREE_INPUT: Int = 4

const val RF_LINED_INPUT: Int = 8

const val RF_BOXED_INPUT: Int = 16

const val RF_CAC_INPUT: Int = 32

const val RF_RIGHT_AND_DOWN: Int = 64

const val RF_LEFT_AND_DOWN: Int = 128

const val RF_DOWN_AND_LEFT: Int = 256

const val RF_DOWN_AND_RIGHT: Int = 512

const val RF_ARBITRARY_ANGLE: Int = 1024

const val RF_LATTICE: Int = 2048

const val RF_ADVISEINKCHANGE: Int = 4096

const val RF_STROKEREORDER: Int = 8192

const val RF_PERSONALIZABLE: Int = 16384

const val RF_PERFORMSLINEBREAKING: Int = 65536

const val RF_REQUIRESSEGMENTATIONBREAKING: Int = 131072

const val FLICK_WM_HANDLED_MASK: UInt = 0x1u

const val NUM_FLICK_DIRECTIONS: UInt = 0x8u

const val WM_TABLET_DEFBASE: UInt = 0x2c0u

const val WM_TABLET_MAXOFFSET: UInt = 0x20u

const val WM_TABLET_ADDED: UInt = 0x2c8u

const val WM_TABLET_DELETED: UInt = 0x2c9u

const val WM_TABLET_FLICK: UInt = 0x2cbu

const val WM_TABLET_QUERYSYSTEMGESTURESTATUS: UInt = 0x2ccu

const val TABLET_DISABLE_PRESSANDHOLD: UInt = 0x1u

const val TABLET_DISABLE_PENTAPFEEDBACK: UInt = 0x8u

const val TABLET_DISABLE_PENBARRELFEEDBACK: UInt = 0x10u

const val TABLET_DISABLE_TOUCHUIFORCEON: UInt = 0x100u

const val TABLET_DISABLE_TOUCHUIFORCEOFF: UInt = 0x200u

const val TABLET_DISABLE_TOUCHSWITCH: UInt = 0x8000u

const val TABLET_DISABLE_FLICKS: UInt = 0x10000u

const val TABLET_ENABLE_FLICKSONCONTEXT: UInt = 0x20000u

const val TABLET_ENABLE_FLICKLEARNINGMODE: UInt = 0x40000u

const val TABLET_DISABLE_SMOOTHSCROLLING: UInt = 0x80000u

const val TABLET_DISABLE_FLICKFALLBACKKEYS: UInt = 0x100000u

const val TABLET_ENABLE_MULTITOUCHDATA: UInt = 0x1000000u

const val MAX_PACKET_PROPERTY_COUNT: UInt = 0x20u

const val MAX_PACKET_BUTTON_COUNT: UInt = 0x20u

const val IP_CURSOR_DOWN: UInt = 0x1u

const val IP_INVERTED: UInt = 0x2u

const val IP_MARGIN: UInt = 0x4u

const val INK_SERIALIZED_FORMAT: String = "Ink Serialized Format"

const val STR_GUID_X: String = "{598A6A8F-52C0-4BA0-93AF-AF357411A561}"

const val STR_GUID_Y: String = "{B53F9F75-04E0-4498-A7EE-C30DBB5A9011}"

const val STR_GUID_Z: String = "{735ADB30-0EBB-4788-A0E4-0F316490055D}"

const val STR_GUID_PAKETSTATUS: String = "{6E0E07BF-AFE7-4CF7-87D1-AF6446208418}"

const val STR_GUID_TIMERTICK: String = "{436510C5-FED3-45D1-8B76-71D3EA7A829D}"

const val STR_GUID_SERIALNUMBER: String = "{78A81B56-0935-4493-BAAE-00541A8A16C4}"

const val STR_GUID_NORMALPRESSURE: String = "{7307502D-F9F4-4E18-B3F2-2CE1B1A3610C}"

const val STR_GUID_TANGENTPRESSURE: String = "{6DA4488B-5244-41EC-905B-32D89AB80809}"

const val STR_GUID_BUTTONPRESSURE: String = "{8B7FEFC4-96AA-4BFE-AC26-8A5F0BE07BF5}"

const val STR_GUID_XTILTORIENTATION: String = "{A8D07B3A-8BF0-40B0-95A9-B80A6BB787BF}"

const val STR_GUID_YTILTORIENTATION: String = "{0E932389-1D77-43AF-AC00-5B950D6D4B2D}"

const val STR_GUID_AZIMUTHORIENTATION: String = "{029123B4-8828-410B-B250-A0536595E5DC}"

const val STR_GUID_ALTITUDEORIENTATION: String = "{82DEC5C7-F6BA-4906-894F-66D68DFC456C}"

const val STR_GUID_TWISTORIENTATION: String = "{0D324960-13B2-41E4-ACE6-7AE9D43D2D3B}"

const val STR_GUID_PITCHROTATION: String = "{7F7E57B7-BE37-4BE1-A356-7A84160E1893}"

const val STR_GUID_ROLLROTATION: String = "{5D5D5E56-6BA9-4C5B-9FB0-851C91714E56}"

const val STR_GUID_YAWROTATION: String = "{6A849980-7C3A-45B7-AA82-90A262950E89}"

const val STR_GUID_WIDTH: String = "{BAABE94D-2712-48F5-BE9D-8F8B5EA0711A}"

const val STR_GUID_HEIGHT: String = "{E61858D2-E447-4218-9D3F-18865C203DF4}"

const val STR_GUID_FINGERCONTACTCONFIDENCE: String = "{E706C804-57F0-4F00-8A0C-853D57789BE9}"

const val STR_GUID_DEVICE_CONTACT_ID: String = "{02585B91-049B-4750-9615-DF8948AB3C9C}"

const val INKRECOGNITIONPROPERTY_LINENUMBER: String = "{DBF29F2C-5289-4BE8-B3D8-6EF63246253E}"

const val INKRECOGNITIONPROPERTY_BOXNUMBER: String = "{2C243E3A-F733-4EB6-B1F8-B5DC5C2C4CDA}"

const val INKRECOGNITIONPROPERTY_SEGMENTATION: String = "{B3C0FE6C-FB51-4164-BA2F-844AF8F983DA}"

const val INKRECOGNITIONPROPERTY_HOTPOINT: String = "{CA6F40DC-5292-452a-91FB-2181C0BEC0DE}"

const val INKRECOGNITIONPROPERTY_MAXIMUMSTROKECOUNT: String = "{BF0EEC4E-4B7D-47a9-8CFA-234DD24BD22A}"

const val INKRECOGNITIONPROPERTY_POINTSPERINCH: String = "{7ED16B76-889C-468e-8276-0021B770187E}"

const val INKRECOGNITIONPROPERTY_CONFIDENCELEVEL: String = "{7DFE11A7-FB5D-4958-8765-154ADF0D833F}"

const val INKRECOGNITIONPROPERTY_LINEMETRICS: String = "{8CC24B27-30A9-4b96-9056-2D3A90DA0727}"

const val FACTOID_NONE: String = "NONE"

const val FACTOID_DEFAULT: String = "DEFAULT"

const val FACTOID_SYSTEMDICTIONARY: String = "SYSDICT"

const val FACTOID_WORDLIST: String = "WORDLIST"

const val FACTOID_EMAIL: String = "EMAIL"

const val FACTOID_WEB: String = "WEB"

const val FACTOID_ONECHAR: String = "ONECHAR"

const val FACTOID_NUMBER: String = "NUMBER"

const val FACTOID_DIGIT: String = "DIGIT"

const val FACTOID_NUMBERSIMPLE: String = "NUMSIMPLE"

const val FACTOID_CURRENCY: String = "CURRENCY"

const val FACTOID_POSTALCODE: String = "POSTALCODE"

const val FACTOID_PERCENT: String = "PERCENT"

const val FACTOID_DATE: String = "DATE"

const val FACTOID_TIME: String = "TIME"

const val FACTOID_TELEPHONE: String = "TELEPHONE"

const val FACTOID_FILENAME: String = "FILENAME"

const val FACTOID_UPPERCHAR: String = "UPPERCHAR"

const val FACTOID_LOWERCHAR: String = "LOWERCHAR"

const val FACTOID_PUNCCHAR: String = "PUNCCHAR"

const val FACTOID_JAPANESECOMMON: String = "JPN_COMMON"

const val FACTOID_CHINESESIMPLECOMMON: String = "CHS_COMMON"

const val FACTOID_CHINESETRADITIONALCOMMON: String = "CHT_COMMON"

const val FACTOID_KOREANCOMMON: String = "KOR_COMMON"

const val FACTOID_HIRAGANA: String = "HIRAGANA"

const val FACTOID_KATAKANA: String = "KATAKANA"

const val FACTOID_KANJICOMMON: String = "KANJI_COMMON"

const val FACTOID_KANJIRARE: String = "KANJI_RARE"

const val FACTOID_BOPOMOFO: String = "BOPOMOFO"

const val FACTOID_JAMO: String = "JAMO"

const val FACTOID_HANGULCOMMON: String = "HANGUL_COMMON"

const val FACTOID_HANGULRARE: String = "HANGUL_RARE"

const val MICROSOFT_PENINPUT_PANEL_PROPERTY_T: String = "Microsoft PenInputPanel 1.5"

const val INKEDIT_CLASSW: String = "INKEDIT"

const val INKEDIT_CLASS: String = "INKEDIT"

const val IEC__BASE: UInt = 0x600u

const val EM_GETINKMODE: UInt = 0x601u

const val EM_SETINKMODE: UInt = 0x602u

const val EM_GETINKINSERTMODE: UInt = 0x603u

const val EM_SETINKINSERTMODE: UInt = 0x604u

const val EM_GETDRAWATTR: UInt = 0x605u

const val EM_SETDRAWATTR: UInt = 0x606u

const val EM_GETRECOTIMEOUT: UInt = 0x607u

const val EM_SETRECOTIMEOUT: UInt = 0x608u

const val EM_GETGESTURESTATUS: UInt = 0x609u

const val EM_SETGESTURESTATUS: UInt = 0x60au

const val EM_GETRECOGNIZER: UInt = 0x60bu

const val EM_SETRECOGNIZER: UInt = 0x60cu

const val EM_GETFACTOID: UInt = 0x60du

const val EM_SETFACTOID: UInt = 0x60eu

const val EM_GETSELINK: UInt = 0x60fu

const val EM_SETSELINK: UInt = 0x610u

const val EM_GETMOUSEICON: UInt = 0x611u

const val EM_SETMOUSEICON: UInt = 0x612u

const val EM_GETMOUSEPOINTER: UInt = 0x613u

const val EM_SETMOUSEPOINTER: UInt = 0x614u

const val EM_GETSTATUS: UInt = 0x615u

const val EM_RECOGNIZE: UInt = 0x616u

const val EM_GETUSEMOUSEFORINPUT: UInt = 0x617u

const val EM_SETUSEMOUSEFORINPUT: UInt = 0x618u

const val EM_SETSELINKDISPLAYMODE: UInt = 0x619u

const val EM_GETSELINKDISPLAYMODE: UInt = 0x61au

const val IECN__BASE: UInt = 0x800u

const val IECN_STROKE: UInt = 0x801u

const val IECN_GESTURE: UInt = 0x802u

const val IECN_RECOGNITIONRESULT: UInt = 0x803u

const val RECOFLAG_WORDMODE: UInt = 0x1u

const val RECOFLAG_COERCE: UInt = 0x2u

const val RECOFLAG_SINGLESEG: UInt = 0x4u

const val RECOFLAG_PREFIXOK: UInt = 0x8u

const val RECOFLAG_LINEMODE: UInt = 0x10u

const val RECOFLAG_DISABLEPERSONALIZATION: UInt = 0x20u

const val RECOFLAG_AUTOSPACE: UInt = 0x40u

const val RECOCONF_LOWCONFIDENCE: Int = -1

const val RECOCONF_MEDIUMCONFIDENCE: UInt = 0x0u

const val RECOCONF_HIGHCONFIDENCE: UInt = 0x1u

const val RECOCONF_NOTSET: UInt = 0x80u

const val GESTURE_NULL: UInt = 0xf000u

const val GESTURE_SCRATCHOUT: UInt = 0xf001u

const val GESTURE_TRIANGLE: UInt = 0xf002u

const val GESTURE_SQUARE: UInt = 0xf003u

const val GESTURE_STAR: UInt = 0xf004u

const val GESTURE_CHECK: UInt = 0xf005u

const val GESTURE_INFINITY: UInt = 0xf006u

const val GESTURE_CROSS: UInt = 0xf007u

const val GESTURE_PARAGRAPH: UInt = 0xf008u

const val GESTURE_SECTION: UInt = 0xf009u

const val GESTURE_BULLET: UInt = 0xf00au

const val GESTURE_BULLET_CROSS: UInt = 0xf00bu

const val GESTURE_SQUIGGLE: UInt = 0xf00cu

const val GESTURE_SWAP: UInt = 0xf00du

const val GESTURE_OPENUP: UInt = 0xf00eu

const val GESTURE_CLOSEUP: UInt = 0xf00fu

const val GESTURE_CURLICUE: UInt = 0xf010u

const val GESTURE_DOUBLE_CURLICUE: UInt = 0xf011u

const val GESTURE_RECTANGLE: UInt = 0xf012u

const val GESTURE_CIRCLE: UInt = 0xf020u

const val GESTURE_DOUBLE_CIRCLE: UInt = 0xf021u

const val GESTURE_CIRCLE_TAP: UInt = 0xf022u

const val GESTURE_CIRCLE_CIRCLE: UInt = 0xf023u

const val GESTURE_CIRCLE_CROSS: UInt = 0xf025u

const val GESTURE_CIRCLE_LINE_VERT: UInt = 0xf026u

const val GESTURE_CIRCLE_LINE_HORZ: UInt = 0xf027u

const val GESTURE_SEMICIRCLE_LEFT: UInt = 0xf028u

const val GESTURE_SEMICIRCLE_RIGHT: UInt = 0xf029u

const val GESTURE_CHEVRON_UP: UInt = 0xf030u

const val GESTURE_CHEVRON_DOWN: UInt = 0xf031u

const val GESTURE_CHEVRON_LEFT: UInt = 0xf032u

const val GESTURE_CHEVRON_RIGHT: UInt = 0xf033u

const val GESTURE_ARROW_UP: UInt = 0xf038u

const val GESTURE_ARROW_DOWN: UInt = 0xf039u

const val GESTURE_ARROW_LEFT: UInt = 0xf03au

const val GESTURE_ARROW_RIGHT: UInt = 0xf03bu

const val GESTURE_DOUBLE_ARROW_UP: UInt = 0xf03cu

const val GESTURE_DOUBLE_ARROW_DOWN: UInt = 0xf03du

const val GESTURE_DOUBLE_ARROW_LEFT: UInt = 0xf03eu

const val GESTURE_DOUBLE_ARROW_RIGHT: UInt = 0xf03fu

const val GESTURE_UP_ARROW_LEFT: UInt = 0xf040u

const val GESTURE_UP_ARROW_RIGHT: UInt = 0xf041u

const val GESTURE_DOWN_ARROW_LEFT: UInt = 0xf042u

const val GESTURE_DOWN_ARROW_RIGHT: UInt = 0xf043u

const val GESTURE_LEFT_ARROW_UP: UInt = 0xf044u

const val GESTURE_LEFT_ARROW_DOWN: UInt = 0xf045u

const val GESTURE_RIGHT_ARROW_UP: UInt = 0xf046u

const val GESTURE_RIGHT_ARROW_DOWN: UInt = 0xf047u

const val GESTURE_UP: UInt = 0xf058u

const val GESTURE_DOWN: UInt = 0xf059u

const val GESTURE_LEFT: UInt = 0xf05au

const val GESTURE_RIGHT: UInt = 0xf05bu

const val GESTURE_DIAGONAL_LEFTUP: UInt = 0xf05cu

const val GESTURE_DIAGONAL_RIGHTUP: UInt = 0xf05du

const val GESTURE_DIAGONAL_LEFTDOWN: UInt = 0xf05eu

const val GESTURE_DIAGONAL_RIGHTDOWN: UInt = 0xf05fu

const val GESTURE_UP_DOWN: UInt = 0xf060u

const val GESTURE_DOWN_UP: UInt = 0xf061u

const val GESTURE_LEFT_RIGHT: UInt = 0xf062u

const val GESTURE_RIGHT_LEFT: UInt = 0xf063u

const val GESTURE_UP_LEFT_LONG: UInt = 0xf064u

const val GESTURE_UP_RIGHT_LONG: UInt = 0xf065u

const val GESTURE_DOWN_LEFT_LONG: UInt = 0xf066u

const val GESTURE_DOWN_RIGHT_LONG: UInt = 0xf067u

const val GESTURE_UP_LEFT: UInt = 0xf068u

const val GESTURE_UP_RIGHT: UInt = 0xf069u

const val GESTURE_DOWN_LEFT: UInt = 0xf06au

const val GESTURE_DOWN_RIGHT: UInt = 0xf06bu

const val GESTURE_LEFT_UP: UInt = 0xf06cu

const val GESTURE_LEFT_DOWN: UInt = 0xf06du

const val GESTURE_RIGHT_UP: UInt = 0xf06eu

const val GESTURE_RIGHT_DOWN: UInt = 0xf06fu

const val GESTURE_LETTER_A: UInt = 0xf080u

const val GESTURE_LETTER_B: UInt = 0xf081u

const val GESTURE_LETTER_C: UInt = 0xf082u

const val GESTURE_LETTER_D: UInt = 0xf083u

const val GESTURE_LETTER_E: UInt = 0xf084u

const val GESTURE_LETTER_F: UInt = 0xf085u

const val GESTURE_LETTER_G: UInt = 0xf086u

const val GESTURE_LETTER_H: UInt = 0xf087u

const val GESTURE_LETTER_I: UInt = 0xf088u

const val GESTURE_LETTER_J: UInt = 0xf089u

const val GESTURE_LETTER_K: UInt = 0xf08au

const val GESTURE_LETTER_L: UInt = 0xf08bu

const val GESTURE_LETTER_M: UInt = 0xf08cu

const val GESTURE_LETTER_N: UInt = 0xf08du

const val GESTURE_LETTER_O: UInt = 0xf08eu

const val GESTURE_LETTER_P: UInt = 0xf08fu

const val GESTURE_LETTER_Q: UInt = 0xf090u

const val GESTURE_LETTER_R: UInt = 0xf091u

const val GESTURE_LETTER_S: UInt = 0xf092u

const val GESTURE_LETTER_T: UInt = 0xf093u

const val GESTURE_LETTER_U: UInt = 0xf094u

const val GESTURE_LETTER_V: UInt = 0xf095u

const val GESTURE_LETTER_W: UInt = 0xf096u

const val GESTURE_LETTER_X: UInt = 0xf097u

const val GESTURE_LETTER_Y: UInt = 0xf098u

const val GESTURE_LETTER_Z: UInt = 0xf099u

const val GESTURE_DIGIT_0: UInt = 0xf09au

const val GESTURE_DIGIT_1: UInt = 0xf09bu

const val GESTURE_DIGIT_2: UInt = 0xf09cu

const val GESTURE_DIGIT_3: UInt = 0xf09du

const val GESTURE_DIGIT_4: UInt = 0xf09eu

const val GESTURE_DIGIT_5: UInt = 0xf09fu

const val GESTURE_DIGIT_6: UInt = 0xf0a0u

const val GESTURE_DIGIT_7: UInt = 0xf0a1u

const val GESTURE_DIGIT_8: UInt = 0xf0a2u

const val GESTURE_DIGIT_9: UInt = 0xf0a3u

const val GESTURE_EXCLAMATION: UInt = 0xf0a4u

const val GESTURE_QUESTION: UInt = 0xf0a5u

const val GESTURE_SHARP: UInt = 0xf0a6u

const val GESTURE_DOLLAR: UInt = 0xf0a7u

const val GESTURE_ASTERISK: UInt = 0xf0a8u

const val GESTURE_PLUS: UInt = 0xf0a9u

const val GESTURE_DOUBLE_UP: UInt = 0xf0b8u

const val GESTURE_DOUBLE_DOWN: UInt = 0xf0b9u

const val GESTURE_DOUBLE_LEFT: UInt = 0xf0bau

const val GESTURE_DOUBLE_RIGHT: UInt = 0xf0bbu

const val GESTURE_TRIPLE_UP: UInt = 0xf0bcu

const val GESTURE_TRIPLE_DOWN: UInt = 0xf0bdu

const val GESTURE_TRIPLE_LEFT: UInt = 0xf0beu

const val GESTURE_TRIPLE_RIGHT: UInt = 0xf0bfu

const val GESTURE_BRACKET_OVER: UInt = 0xf0e4u

const val GESTURE_BRACKET_UNDER: UInt = 0xf0e5u

const val GESTURE_BRACKET_LEFT: UInt = 0xf0e6u

const val GESTURE_BRACKET_RIGHT: UInt = 0xf0e7u

const val GESTURE_BRACE_OVER: UInt = 0xf0e8u

const val GESTURE_BRACE_UNDER: UInt = 0xf0e9u

const val GESTURE_BRACE_LEFT: UInt = 0xf0eau

const val GESTURE_BRACE_RIGHT: UInt = 0xf0ebu

const val GESTURE_TAP: UInt = 0xf0f0u

const val GESTURE_DOUBLE_TAP: UInt = 0xf0f1u

const val GESTURE_TRIPLE_TAP: UInt = 0xf0f2u

const val GESTURE_QUAD_TAP: UInt = 0xf0f3u

const val FACILITY_INK: UInt = 0x28u

val GUID_PACKETPROPERTY_GUID_X: CValue<GUID> get() = guidOf(0x598a6a8fu, 0x52c0u, 0x4ba0u, 0x93afaf357411a561uL)

val GUID_PACKETPROPERTY_GUID_Y: CValue<GUID> get() = guidOf(0xb53f9f75u, 0x4e0u, 0x4498u, 0xa7eec30dbb5a9011uL)

val GUID_PACKETPROPERTY_GUID_Z: CValue<GUID> get() = guidOf(0x735adb30u, 0xebbu, 0x4788u, 0xa0e40f316490055duL)

val GUID_PACKETPROPERTY_GUID_PACKET_STATUS: CValue<GUID> get() = guidOf(0x6e0e07bfu, 0xafe7u, 0x4cf7u, 0x87d1af6446208418uL)

val GUID_PACKETPROPERTY_GUID_TIMER_TICK: CValue<GUID> get() = guidOf(0x436510c5u, 0xfed3u, 0x45d1u, 0x8b7671d3ea7a829duL)

val GUID_PACKETPROPERTY_GUID_SERIAL_NUMBER: CValue<GUID> get() = guidOf(0x78a81b56u, 0x935u, 0x4493u, 0xbaae00541a8a16c4uL)

val GUID_PACKETPROPERTY_GUID_NORMAL_PRESSURE: CValue<GUID> get() = guidOf(0x7307502du, 0xf9f4u, 0x4e18u, 0xb3f22ce1b1a3610cuL)

val GUID_PACKETPROPERTY_GUID_TANGENT_PRESSURE: CValue<GUID> get() = guidOf(0x6da4488bu, 0x5244u, 0x41ecu, 0x905b32d89ab80809uL)

val GUID_PACKETPROPERTY_GUID_BUTTON_PRESSURE: CValue<GUID> get() = guidOf(0x8b7fefc4u, 0x96aau, 0x4bfeu, 0xac268a5f0be07bf5uL)

val GUID_PACKETPROPERTY_GUID_X_TILT_ORIENTATION: CValue<GUID> get() = guidOf(0xa8d07b3au, 0x8bf0u, 0x40b0u, 0x95a9b80a6bb787bfuL)

val GUID_PACKETPROPERTY_GUID_Y_TILT_ORIENTATION: CValue<GUID> get() = guidOf(0xe932389u, 0x1d77u, 0x43afu, 0xac005b950d6d4b2duL)

val GUID_PACKETPROPERTY_GUID_AZIMUTH_ORIENTATION: CValue<GUID> get() = guidOf(0x29123b4u, 0x8828u, 0x410bu, 0xb250a0536595e5dcuL)

val GUID_PACKETPROPERTY_GUID_ALTITUDE_ORIENTATION: CValue<GUID> get() = guidOf(0x82dec5c7u, 0xf6bau, 0x4906u, 0x894f66d68dfc456cuL)

val GUID_PACKETPROPERTY_GUID_TWIST_ORIENTATION: CValue<GUID> get() = guidOf(0xd324960u, 0x13b2u, 0x41e4u, 0xace67ae9d43d2d3buL)

val GUID_PACKETPROPERTY_GUID_PITCH_ROTATION: CValue<GUID> get() = guidOf(0x7f7e57b7u, 0xbe37u, 0x4be1u, 0xa3567a84160e1893uL)

val GUID_PACKETPROPERTY_GUID_ROLL_ROTATION: CValue<GUID> get() = guidOf(0x5d5d5e56u, 0x6ba9u, 0x4c5bu, 0x9fb0851c91714e56uL)

val GUID_PACKETPROPERTY_GUID_YAW_ROTATION: CValue<GUID> get() = guidOf(0x6a849980u, 0x7c3au, 0x45b7u, 0xaa8290a262950e89uL)

val GUID_PACKETPROPERTY_GUID_WIDTH: CValue<GUID> get() = guidOf(0xbaabe94du, 0x2712u, 0x48f5u, 0xbe9d8f8b5ea0711auL)

val GUID_PACKETPROPERTY_GUID_HEIGHT: CValue<GUID> get() = guidOf(0xe61858d2u, 0xe447u, 0x4218u, 0x9d3f18865c203df4uL)

val GUID_PACKETPROPERTY_GUID_FINGERCONTACTCONFIDENCE: CValue<GUID> get() = guidOf(0xe706c804u, 0x57f0u, 0x4f00u, 0x8a0c853d57789be9uL)

val GUID_PACKETPROPERTY_GUID_DEVICE_CONTACT_ID: CValue<GUID> get() = guidOf(0x2585b91u, 0x49bu, 0x4750u, 0x9615df8948ab3c9cuL)

const val InkMinTransparencyValue: Int = 0

const val InkMaxTransparencyValue: Int = 255

const val InkCollectorClipInkToMargin: Int = 0

const val InkCollectorDefaultMargin: Int = -2147483648

val GUID_GESTURE_DATA: CValue<GUID> get() = guidOf(0x41e4ec0fu, 0x26aau, 0x455au, 0x9aa52cd36cf63fb9uL)

val GUID_DYNAMIC_RENDERER_CACHED_DATA: CValue<GUID> get() = guidOf(0xbf531b92u, 0x25bfu, 0x4a95u, 0x89ad0e476b34b4f5uL)

fun CreateRecognizer(pCLSID: CPointer<*>?, phrec: CPointer<*>?): Int = proc(procs, 0, "inkobjcore.dll", "CreateRecognizer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCLSID), address(phrec))

fun CreateRecognizer(pCLSID: CValuesRef<*>?, phrec: CValuesRef<*>?): Int = memScoped { CreateRecognizer(pCLSID?.getPointer(this), phrec?.getPointer(this)) }

fun DestroyRecognizer(hrec: CPointer<*>?): Int = proc(procs, 1, "inkobjcore.dll", "DestroyRecognizer").toCPointer<CFunction<(Long) -> Int>>()!!(address(hrec))

fun DestroyRecognizer(hrec: CValuesRef<*>?): Int = memScoped { DestroyRecognizer(hrec?.getPointer(this)) }

fun GetRecoAttributes(hrec: CPointer<*>?, pRecoAttrs: CPointer<*>?): Int = proc(procs, 2, "inkobjcore.dll", "GetRecoAttributes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrec), address(pRecoAttrs))

fun GetRecoAttributes(hrec: CValuesRef<*>?, pRecoAttrs: CValuesRef<*>?): Int = memScoped { GetRecoAttributes(hrec?.getPointer(this), pRecoAttrs?.getPointer(this)) }

fun CreateContext(hrec: CPointer<*>?, phrc: CPointer<*>?): Int = proc(procs, 3, "inkobjcore.dll", "CreateContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrec), address(phrc))

fun CreateContext(hrec: CValuesRef<*>?, phrc: CValuesRef<*>?): Int = memScoped { CreateContext(hrec?.getPointer(this), phrc?.getPointer(this)) }

fun DestroyContext(hrc: CPointer<*>?): Int = proc(procs, 4, "inkobjcore.dll", "DestroyContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(hrc))

fun DestroyContext(hrc: CValuesRef<*>?): Int = memScoped { DestroyContext(hrc?.getPointer(this)) }

fun GetResultPropertyList(hrec: CPointer<*>?, pPropertyCount: CPointer<*>?, pPropertyGuid: CPointer<*>?): Int = proc(procs, 5, "inkobjcore.dll", "GetResultPropertyList").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrec), address(pPropertyCount), address(pPropertyGuid))

fun GetResultPropertyList(hrec: CValuesRef<*>?, pPropertyCount: CValuesRef<*>?, pPropertyGuid: CValuesRef<*>?): Int = memScoped { GetResultPropertyList(hrec?.getPointer(this), pPropertyCount?.getPointer(this), pPropertyGuid?.getPointer(this)) }

fun GetPreferredPacketDescription(hrec: CPointer<*>?, pPacketDescription: CPointer<*>?): Int = proc(procs, 6, "inkobjcore.dll", "GetPreferredPacketDescription").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrec), address(pPacketDescription))

fun GetPreferredPacketDescription(hrec: CValuesRef<*>?, pPacketDescription: CValuesRef<*>?): Int = memScoped { GetPreferredPacketDescription(hrec?.getPointer(this), pPacketDescription?.getPointer(this)) }

fun GetUnicodeRanges(hrec: CPointer<*>?, pcRanges: CPointer<*>?, pcr: CPointer<*>?): Int = proc(procs, 7, "inkobjcore.dll", "GetUnicodeRanges").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrec), address(pcRanges), address(pcr))

fun GetUnicodeRanges(hrec: CValuesRef<*>?, pcRanges: CValuesRef<*>?, pcr: CValuesRef<*>?): Int = memScoped { GetUnicodeRanges(hrec?.getPointer(this), pcRanges?.getPointer(this), pcr?.getPointer(this)) }

fun AddStroke(hrc: CPointer<*>?, pPacketDesc: CPointer<*>?, cbPacket: UInt, pPacket: CPointer<*>?, pXForm: CPointer<*>?): Int = proc(procs, 8, "inkobjcore.dll", "AddStroke").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hrc), address(pPacketDesc), cbPacket.toInt(), address(pPacket), address(pXForm))

fun AddStroke(hrc: CValuesRef<*>?, pPacketDesc: CValuesRef<*>?, cbPacket: UInt, pPacket: CValuesRef<*>?, pXForm: CValuesRef<*>?): Int = memScoped { AddStroke(hrc?.getPointer(this), pPacketDesc?.getPointer(this), cbPacket, pPacket?.getPointer(this), pXForm?.getPointer(this)) }

fun GetBestResultString(hrc: CPointer<*>?, pcSize: CPointer<*>?, pwcBestResult: CPointer<*>?): Int = proc(procs, 9, "inkobjcore.dll", "GetBestResultString").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrc), address(pcSize), address(pwcBestResult))

fun GetBestResultString(hrc: CValuesRef<*>?, pcSize: CValuesRef<*>?, pwcBestResult: CValuesRef<*>?): Int = memScoped { GetBestResultString(hrc?.getPointer(this), pcSize?.getPointer(this), pwcBestResult?.getPointer(this)) }

fun DestroyAlternate(hrcalt: CPointer<*>?): Int = proc(procs, 10, "inkobjcore.dll", "DestroyAlternate").toCPointer<CFunction<(Long) -> Int>>()!!(address(hrcalt))

fun DestroyAlternate(hrcalt: CValuesRef<*>?): Int = memScoped { DestroyAlternate(hrcalt?.getPointer(this)) }

fun SetGuide(hrc: CPointer<*>?, pGuide: CPointer<*>?, iIndex: UInt): Int = proc(procs, 11, "inkobjcore.dll", "SetGuide").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hrc), address(pGuide), iIndex.toInt())

fun SetGuide(hrc: CValuesRef<*>?, pGuide: CValuesRef<*>?, iIndex: UInt): Int = memScoped { SetGuide(hrc?.getPointer(this), pGuide?.getPointer(this), iIndex) }

fun GetGuide(hrc: CPointer<*>?, pGuide: CPointer<*>?, piIndex: CPointer<*>?): Int = proc(procs, 12, "inkobjcore.dll", "GetGuide").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrc), address(pGuide), address(piIndex))

fun GetGuide(hrc: CValuesRef<*>?, pGuide: CValuesRef<*>?, piIndex: CValuesRef<*>?): Int = memScoped { GetGuide(hrc?.getPointer(this), pGuide?.getPointer(this), piIndex?.getPointer(this)) }

fun AdviseInkChange(hrc: CPointer<*>?, bNewStroke: Int): Int = proc(procs, 13, "inkobjcore.dll", "AdviseInkChange").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hrc), bNewStroke)

fun AdviseInkChange(hrc: CValuesRef<*>?, bNewStroke: Int): Int = memScoped { AdviseInkChange(hrc?.getPointer(this), bNewStroke) }

fun SetCACMode(hrc: CPointer<*>?, iMode: Int): Int = proc(procs, 14, "inkobjcore.dll", "SetCACMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hrc), iMode)

fun SetCACMode(hrc: CValuesRef<*>?, iMode: Int): Int = memScoped { SetCACMode(hrc?.getPointer(this), iMode) }

fun EndInkInput(hrc: CPointer<*>?): Int = proc(procs, 15, "inkobjcore.dll", "EndInkInput").toCPointer<CFunction<(Long) -> Int>>()!!(address(hrc))

fun EndInkInput(hrc: CValuesRef<*>?): Int = memScoped { EndInkInput(hrc?.getPointer(this)) }

fun CloneContext(hrc: CPointer<*>?, pCloneHrc: CPointer<*>?): Int = proc(procs, 16, "inkobjcore.dll", "CloneContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrc), address(pCloneHrc))

fun CloneContext(hrc: CValuesRef<*>?, pCloneHrc: CValuesRef<*>?): Int = memScoped { CloneContext(hrc?.getPointer(this), pCloneHrc?.getPointer(this)) }

fun ResetContext(hrc: CPointer<*>?): Int = proc(procs, 17, "inkobjcore.dll", "ResetContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(hrc))

fun ResetContext(hrc: CValuesRef<*>?): Int = memScoped { ResetContext(hrc?.getPointer(this)) }

fun Process(hrc: CPointer<*>?, pbPartialProcessing: CPointer<*>?): Int = proc(procs, 18, "inkobjcore.dll", "Process").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrc), address(pbPartialProcessing))

fun Process(hrc: CValuesRef<*>?, pbPartialProcessing: CValuesRef<*>?): Int = memScoped { Process(hrc?.getPointer(this), pbPartialProcessing?.getPointer(this)) }

fun SetFactoid(hrc: CPointer<*>?, cwcFactoid: UInt, pwcFactoid: CPointer<*>?): Int = proc(procs, 19, "inkobjcore.dll", "SetFactoid").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hrc), cwcFactoid.toInt(), address(pwcFactoid))

fun SetFactoid(hrc: CValuesRef<*>?, cwcFactoid: UInt, pwcFactoid: CValuesRef<*>?): Int = memScoped { SetFactoid(hrc?.getPointer(this), cwcFactoid, pwcFactoid?.getPointer(this)) }

fun SetFlags(hrc: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 20, "inkobjcore.dll", "SetFlags").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hrc), dwFlags.toInt())

fun SetFlags(hrc: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetFlags(hrc?.getPointer(this), dwFlags) }

fun GetLatticePtr(hrc: CPointer<*>?, ppLattice: CPointer<*>?): Int = proc(procs, 21, "inkobjcore.dll", "GetLatticePtr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrc), address(ppLattice))

fun GetLatticePtr(hrc: CValuesRef<*>?, ppLattice: CValuesRef<*>?): Int = memScoped { GetLatticePtr(hrc?.getPointer(this), ppLattice?.getPointer(this)) }

fun SetTextContext(hrc: CPointer<*>?, cwcBefore: UInt, pwcBefore: CPointer<*>?, cwcAfter: UInt, pwcAfter: CPointer<*>?): Int = proc(procs, 22, "inkobjcore.dll", "SetTextContext").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hrc), cwcBefore.toInt(), address(pwcBefore), cwcAfter.toInt(), address(pwcAfter))

fun SetTextContext(hrc: CValuesRef<*>?, cwcBefore: UInt, pwcBefore: CValuesRef<*>?, cwcAfter: UInt, pwcAfter: CValuesRef<*>?): Int = memScoped { SetTextContext(hrc?.getPointer(this), cwcBefore, pwcBefore?.getPointer(this), cwcAfter, pwcAfter?.getPointer(this)) }

fun GetEnabledUnicodeRanges(hrc: CPointer<*>?, pcRanges: CPointer<*>?, pcr: CPointer<*>?): Int = proc(procs, 23, "inkobjcore.dll", "GetEnabledUnicodeRanges").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrc), address(pcRanges), address(pcr))

fun GetEnabledUnicodeRanges(hrc: CValuesRef<*>?, pcRanges: CValuesRef<*>?, pcr: CValuesRef<*>?): Int = memScoped { GetEnabledUnicodeRanges(hrc?.getPointer(this), pcRanges?.getPointer(this), pcr?.getPointer(this)) }

fun SetEnabledUnicodeRanges(hrc: CPointer<*>?, cRanges: UInt, pcr: CPointer<*>?): Int = proc(procs, 24, "inkobjcore.dll", "SetEnabledUnicodeRanges").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hrc), cRanges.toInt(), address(pcr))

fun SetEnabledUnicodeRanges(hrc: CValuesRef<*>?, cRanges: UInt, pcr: CValuesRef<*>?): Int = memScoped { SetEnabledUnicodeRanges(hrc?.getPointer(this), cRanges, pcr?.getPointer(this)) }

fun GetContextPropertyList(hrc: CPointer<*>?, pcProperties: CPointer<*>?, pPropertyGUIDS: CPointer<*>?): Int = proc(procs, 25, "inkobjcore.dll", "GetContextPropertyList").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrc), address(pcProperties), address(pPropertyGUIDS))

fun GetContextPropertyList(hrc: CValuesRef<*>?, pcProperties: CValuesRef<*>?, pPropertyGUIDS: CValuesRef<*>?): Int = memScoped { GetContextPropertyList(hrc?.getPointer(this), pcProperties?.getPointer(this), pPropertyGUIDS?.getPointer(this)) }

fun GetContextPropertyValue(hrc: CPointer<*>?, pGuid: CPointer<*>?, pcbSize: CPointer<*>?, pProperty: CPointer<*>?): Int = proc(procs, 26, "inkobjcore.dll", "GetContextPropertyValue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hrc), address(pGuid), address(pcbSize), address(pProperty))

fun GetContextPropertyValue(hrc: CValuesRef<*>?, pGuid: CValuesRef<*>?, pcbSize: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { GetContextPropertyValue(hrc?.getPointer(this), pGuid?.getPointer(this), pcbSize?.getPointer(this), pProperty?.getPointer(this)) }

fun SetContextPropertyValue(hrc: CPointer<*>?, pGuid: CPointer<*>?, cbSize: UInt, pProperty: CPointer<*>?): Int = proc(procs, 27, "inkobjcore.dll", "SetContextPropertyValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hrc), address(pGuid), cbSize.toInt(), address(pProperty))

fun SetContextPropertyValue(hrc: CValuesRef<*>?, pGuid: CValuesRef<*>?, cbSize: UInt, pProperty: CValuesRef<*>?): Int = memScoped { SetContextPropertyValue(hrc?.getPointer(this), pGuid?.getPointer(this), cbSize, pProperty?.getPointer(this)) }

fun IsStringSupported(hrc: CPointer<*>?, wcString: UInt, pwcString: CPointer<*>?): Int = proc(procs, 28, "inkobjcore.dll", "IsStringSupported").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hrc), wcString.toInt(), address(pwcString))

fun IsStringSupported(hrc: CValuesRef<*>?, wcString: UInt, pwcString: CValuesRef<*>?): Int = memScoped { IsStringSupported(hrc?.getPointer(this), wcString, pwcString?.getPointer(this)) }

fun SetWordList(hrc: CPointer<*>?, hwl: CPointer<*>?): Int = proc(procs, 29, "inkobjcore.dll", "SetWordList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrc), address(hwl))

fun SetWordList(hrc: CValuesRef<*>?, hwl: CValuesRef<*>?): Int = memScoped { SetWordList(hrc?.getPointer(this), hwl?.getPointer(this)) }

fun GetContextPreferenceFlags(hrc: CPointer<*>?, pdwContextPreferenceFlags: CPointer<*>?): Int = proc(procs, 30, "inkobjcore.dll", "GetContextPreferenceFlags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrc), address(pdwContextPreferenceFlags))

fun GetContextPreferenceFlags(hrc: CValuesRef<*>?, pdwContextPreferenceFlags: CValuesRef<*>?): Int = memScoped { GetContextPreferenceFlags(hrc?.getPointer(this), pdwContextPreferenceFlags?.getPointer(this)) }

fun GetRightSeparator(hrc: CPointer<*>?, pcSize: CPointer<*>?, pwcRightSeparator: CPointer<*>?): Int = proc(procs, 31, "inkobjcore.dll", "GetRightSeparator").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrc), address(pcSize), address(pwcRightSeparator))

fun GetRightSeparator(hrc: CValuesRef<*>?, pcSize: CValuesRef<*>?, pwcRightSeparator: CValuesRef<*>?): Int = memScoped { GetRightSeparator(hrc?.getPointer(this), pcSize?.getPointer(this), pwcRightSeparator?.getPointer(this)) }

fun GetLeftSeparator(hrc: CPointer<*>?, pcSize: CPointer<*>?, pwcLeftSeparator: CPointer<*>?): Int = proc(procs, 32, "inkobjcore.dll", "GetLeftSeparator").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrc), address(pcSize), address(pwcLeftSeparator))

fun GetLeftSeparator(hrc: CValuesRef<*>?, pcSize: CValuesRef<*>?, pwcLeftSeparator: CValuesRef<*>?): Int = memScoped { GetLeftSeparator(hrc?.getPointer(this), pcSize?.getPointer(this), pwcLeftSeparator?.getPointer(this)) }

fun DestroyWordList(hwl: CPointer<*>?): Int = proc(procs, 33, "inkobjcore.dll", "DestroyWordList").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwl))

fun DestroyWordList(hwl: CValuesRef<*>?): Int = memScoped { DestroyWordList(hwl?.getPointer(this)) }

fun AddWordsToWordList(hwl: CPointer<*>?, pwcWords: CPointer<*>?): Int = proc(procs, 34, "inkobjcore.dll", "AddWordsToWordList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwl), address(pwcWords))

fun AddWordsToWordList(hwl: CValuesRef<*>?, pwcWords: CValuesRef<*>?): Int = memScoped { AddWordsToWordList(hwl?.getPointer(this), pwcWords?.getPointer(this)) }

fun MakeWordList(hrec: CPointer<*>?, pBuffer: CPointer<*>?, phwl: CPointer<*>?): Int = proc(procs, 35, "inkobjcore.dll", "MakeWordList").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrec), address(pBuffer), address(phwl))

fun MakeWordList(hrec: CValuesRef<*>?, pBuffer: CValuesRef<*>?, phwl: CValuesRef<*>?): Int = memScoped { MakeWordList(hrec?.getPointer(this), pBuffer?.getPointer(this), phwl?.getPointer(this)) }

fun GetAllRecognizers(recognizerClsids: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 36, "inkobjcore.dll", "GetAllRecognizers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(recognizerClsids), address(count))

fun GetAllRecognizers(recognizerClsids: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetAllRecognizers(recognizerClsids?.getPointer(this), count?.getPointer(this)) }

fun LoadCachedAttributes(clsid: CValue<GUID>, pRecoAttributes: CPointer<*>?): Int = memScoped { proc(procs, 37, "inkobjcore.dll", "LoadCachedAttributes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(clsid.getPointer(this), sizeOf<GUID>()), address(pRecoAttributes)) }

fun LoadCachedAttributes(clsid: CValue<GUID>, pRecoAttributes: CValuesRef<*>?): Int = memScoped { LoadCachedAttributes(clsid, pRecoAttributes?.getPointer(this)) }

typealias AppearanceConstants = Int

const val rtfFlat: Int = 0

const val rtfThreeD: Int = 1

typealias BorderStyleConstants = Int

const val rtfNoBorder: Int = 0

const val rtfFixedSingle: Int = 1

class CHARACTER_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wcLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cChars: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias CONFIDENCE_LEVEL = Int

const val CFL_STRONG: Int = 0

const val CFL_INTERMEDIATE: Int = 1

const val CFL_POOR: Int = 2

typealias CorrectionMode = Int

const val CorrectionMode_NotVisible: Int = 0

const val CorrectionMode_PreInsertion: Int = 1

const val CorrectionMode_PostInsertionCollapsed: Int = 2

const val CorrectionMode_PostInsertionExpanded: Int = 3

typealias CorrectionPosition = Int

const val CorrectionPosition_Auto: Int = 0

const val CorrectionPosition_Bottom: Int = 1

const val CorrectionPosition_Top: Int = 2

typealias DISPID_Ink = Int

const val DISPID_IStrokes: Int = 1

const val DISPID_IExtendedProperties: Int = 2

const val DISPID_IGetBoundingBox: Int = 3

const val DISPID_IDeleteStrokes: Int = 4

const val DISPID_IDeleteStroke: Int = 5

const val DISPID_IExtractStrokes: Int = 6

const val DISPID_IExtractWithRectangle: Int = 7

const val DISPID_IDirty: Int = 8

const val DISPID_ICustomStrokes: Int = 9

const val DISPID_IClone: Int = 10

const val DISPID_IHitTestCircle: Int = 11

const val DISPID_IHitTestWithRectangle: Int = 12

const val DISPID_IHitTestWithLasso: Int = 13

const val DISPID_INearestPoint: Int = 14

const val DISPID_ICreateStrokes: Int = 15

const val DISPID_ICreateStroke: Int = 16

const val DISPID_IAddStrokesAtRectangle: Int = 17

const val DISPID_IClip: Int = 18

const val DISPID_ISave: Int = 19

const val DISPID_ILoad: Int = 20

const val DISPID_ICreateStrokeFromPoints: Int = 21

const val DISPID_IClipboardCopyWithRectangle: Int = 22

const val DISPID_IClipboardCopy: Int = 23

const val DISPID_ICanPaste: Int = 24

const val DISPID_IClipboardPaste: Int = 25

typealias DISPID_InkCollector = Int

const val DISPID_ICEnabled: Int = 1

const val DISPID_ICHwnd: Int = 2

const val DISPID_ICPaint: Int = 3

const val DISPID_ICText: Int = 4

const val DISPID_ICDefaultDrawingAttributes: Int = 5

const val DISPID_ICRenderer: Int = 6

const val DISPID_ICInk: Int = 7

const val DISPID_ICAutoRedraw: Int = 8

const val DISPID_ICCollectingInk: Int = 9

const val DISPID_ICSetEventInterest: Int = 10

const val DISPID_ICGetEventInterest: Int = 11

const val DISPID_IOEditingMode: Int = 12

const val DISPID_IOSelection: Int = 13

const val DISPID_IOAttachMode: Int = 14

const val DISPID_IOHitTestSelection: Int = 15

const val DISPID_IODraw: Int = 16

const val DISPID_IPPicture: Int = 17

const val DISPID_IPSizeMode: Int = 18

const val DISPID_IPBackColor: Int = 19

const val DISPID_ICCursors: Int = 20

const val DISPID_ICMarginX: Int = 21

const val DISPID_ICMarginY: Int = 22

const val DISPID_ICSetWindowInputRectangle: Int = 23

const val DISPID_ICGetWindowInputRectangle: Int = 24

const val DISPID_ICTablet: Int = 25

const val DISPID_ICSetAllTabletsMode: Int = 26

const val DISPID_ICSetSingleTabletIntegratedMode: Int = 27

const val DISPID_ICCollectionMode: Int = 28

const val DISPID_ICSetGestureStatus: Int = 29

const val DISPID_ICGetGestureStatus: Int = 30

const val DISPID_ICDynamicRendering: Int = 31

const val DISPID_ICDesiredPacketDescription: Int = 32

const val DISPID_IOEraserMode: Int = 33

const val DISPID_IOEraserWidth: Int = 34

const val DISPID_ICMouseIcon: Int = 35

const val DISPID_ICMousePointer: Int = 36

const val DISPID_IPInkEnabled: Int = 37

const val DISPID_ICSupportHighContrastInk: Int = 38

const val DISPID_IOSupportHighContrastSelectionUI: Int = 39

typealias DISPID_InkCollectorEvent = Int

const val DISPID_ICEStroke: Int = 1

const val DISPID_ICECursorDown: Int = 2

const val DISPID_ICENewPackets: Int = 3

const val DISPID_ICENewInAirPackets: Int = 4

const val DISPID_ICECursorButtonDown: Int = 5

const val DISPID_ICECursorButtonUp: Int = 6

const val DISPID_ICECursorInRange: Int = 7

const val DISPID_ICECursorOutOfRange: Int = 8

const val DISPID_ICESystemGesture: Int = 9

const val DISPID_ICEGesture: Int = 10

const val DISPID_ICETabletAdded: Int = 11

const val DISPID_ICETabletRemoved: Int = 12

const val DISPID_IOEPainting: Int = 13

const val DISPID_IOEPainted: Int = 14

const val DISPID_IOESelectionChanging: Int = 15

const val DISPID_IOESelectionChanged: Int = 16

const val DISPID_IOESelectionMoving: Int = 17

const val DISPID_IOESelectionMoved: Int = 18

const val DISPID_IOESelectionResizing: Int = 19

const val DISPID_IOESelectionResized: Int = 20

const val DISPID_IOEStrokesDeleting: Int = 21

const val DISPID_IOEStrokesDeleted: Int = 22

const val DISPID_IPEChangeUICues: Int = 23

const val DISPID_IPEClick: Int = 24

const val DISPID_IPEDblClick: Int = 25

const val DISPID_IPEInvalidated: Int = 26

const val DISPID_IPEMouseDown: Int = 27

const val DISPID_IPEMouseEnter: Int = 28

const val DISPID_IPEMouseHover: Int = 29

const val DISPID_IPEMouseLeave: Int = 30

const val DISPID_IPEMouseMove: Int = 31

const val DISPID_IPEMouseUp: Int = 32

const val DISPID_IPEMouseWheel: Int = 33

const val DISPID_IPESizeModeChanged: Int = 34

const val DISPID_IPEStyleChanged: Int = 35

const val DISPID_IPESystemColorsChanged: Int = 36

const val DISPID_IPEKeyDown: Int = 37

const val DISPID_IPEKeyPress: Int = 38

const val DISPID_IPEKeyUp: Int = 39

const val DISPID_IPEResize: Int = 40

const val DISPID_IPESizeChanged: Int = 41

typealias DISPID_InkCursor = Int

const val DISPID_ICsrName: Int = 0

const val DISPID_ICsrId: Int = 1

const val DISPID_ICsrDrawingAttributes: Int = 2

const val DISPID_ICsrButtons: Int = 3

const val DISPID_ICsrInverted: Int = 4

const val DISPID_ICsrTablet: Int = 5

typealias DISPID_InkCursorButton = Int

const val DISPID_ICBName: Int = 0

const val DISPID_ICBId: Int = 1

const val DISPID_ICBState: Int = 2

typealias DISPID_InkCursorButtons = Int

const val DISPID_ICBs_NewEnum: Int = -4

const val DISPID_ICBsItem: Int = 0

const val DISPID_ICBsCount: Int = 1

typealias DISPID_InkCursors = Int

const val DISPID_ICs_NewEnum: Int = -4

const val DISPID_ICsItem: Int = 0

const val DISPID_ICsCount: Int = 1

typealias DISPID_InkCustomStrokes = Int

const val DISPID_ICSs_NewEnum: Int = -4

const val DISPID_ICSsItem: Int = 0

const val DISPID_ICSsCount: Int = 1

const val DISPID_ICSsAdd: Int = 2

const val DISPID_ICSsRemove: Int = 3

const val DISPID_ICSsClear: Int = 4

typealias DISPID_InkDivider = Int

const val DISPID_IInkDivider_Strokes: Int = 1

const val DISPID_IInkDivider_RecognizerContext: Int = 2

const val DISPID_IInkDivider_LineHeight: Int = 3

const val DISPID_IInkDivider_Divide: Int = 4

typealias DISPID_InkDivisionResult = Int

const val DISPID_IInkDivisionResult_Strokes: Int = 1

const val DISPID_IInkDivisionResult_ResultByType: Int = 2

typealias DISPID_InkDivisionUnit = Int

const val DISPID_IInkDivisionUnit_Strokes: Int = 1

const val DISPID_IInkDivisionUnit_DivisionType: Int = 2

const val DISPID_IInkDivisionUnit_RecognizedString: Int = 3

const val DISPID_IInkDivisionUnit_RotationTransform: Int = 4

typealias DISPID_InkDivisionUnits = Int

const val DISPID_IInkDivisionUnits_NewEnum: Int = -4

const val DISPID_IInkDivisionUnits_Item: Int = 0

const val DISPID_IInkDivisionUnits_Count: Int = 1

typealias DISPID_InkDrawingAttributes = Int

const val DISPID_DAHeight: Int = 1

const val DISPID_DAColor: Int = 2

const val DISPID_DAWidth: Int = 3

const val DISPID_DAFitToCurve: Int = 4

const val DISPID_DAIgnorePressure: Int = 5

const val DISPID_DAAntiAliased: Int = 6

const val DISPID_DATransparency: Int = 7

const val DISPID_DARasterOperation: Int = 8

const val DISPID_DAPenTip: Int = 9

const val DISPID_DAClone: Int = 10

const val DISPID_DAExtendedProperties: Int = 11

typealias DISPID_InkEdit = Int

const val DISPID_Text: Int = 0

const val DISPID_TextRTF: Int = 1

const val DISPID_Hwnd: Int = 2

const val DISPID_DisableNoScroll: Int = 3

const val DISPID_Locked: Int = 4

const val DISPID_Enabled: Int = 5

const val DISPID_MaxLength: Int = 6

const val DISPID_MultiLine: Int = 7

const val DISPID_ScrollBars: Int = 8

const val DISPID_RTSelStart: Int = 9

const val DISPID_RTSelLength: Int = 10

const val DISPID_RTSelText: Int = 11

const val DISPID_SelAlignment: Int = 12

const val DISPID_SelBold: Int = 13

const val DISPID_SelCharOffset: Int = 14

const val DISPID_SelColor: Int = 15

const val DISPID_SelFontName: Int = 16

const val DISPID_SelFontSize: Int = 17

const val DISPID_SelItalic: Int = 18

const val DISPID_SelRTF: Int = 19

const val DISPID_SelUnderline: Int = 20

const val DISPID_DragIcon: Int = 21

const val DISPID_Status: Int = 22

const val DISPID_UseMouseForInput: Int = 23

const val DISPID_InkMode: Int = 24

const val DISPID_InkInsertMode: Int = 25

const val DISPID_RecoTimeout: Int = 26

const val DISPID_DrawAttr: Int = 27

const val DISPID_Recognizer: Int = 28

const val DISPID_Factoid: Int = 29

const val DISPID_SelInk: Int = 30

const val DISPID_SelInksDisplayMode: Int = 31

const val DISPID_Recognize: Int = 32

const val DISPID_GetGestStatus: Int = 33

const val DISPID_SetGestStatus: Int = 34

const val DISPID_Refresh: Int = 35

typealias DISPID_InkEditEvents = Int

const val DISPID_IeeChange: Int = 1

const val DISPID_IeeSelChange: Int = 2

const val DISPID_IeeKeyDown: Int = 3

const val DISPID_IeeKeyUp: Int = 4

const val DISPID_IeeMouseUp: Int = 5

const val DISPID_IeeMouseDown: Int = 6

const val DISPID_IeeKeyPress: Int = 7

const val DISPID_IeeDblClick: Int = 8

const val DISPID_IeeClick: Int = 9

const val DISPID_IeeMouseMove: Int = 10

const val DISPID_IeeCursorDown: Int = 21

const val DISPID_IeeStroke: Int = 22

const val DISPID_IeeGesture: Int = 23

const val DISPID_IeeRecognitionResult: Int = 24

typealias DISPID_InkEvent = Int

const val DISPID_IEInkAdded: Int = 1

const val DISPID_IEInkDeleted: Int = 2

typealias DISPID_InkExtendedProperties = Int

const val DISPID_IEPs_NewEnum: Int = -4

const val DISPID_IEPsItem: Int = 0

const val DISPID_IEPsCount: Int = 1

const val DISPID_IEPsAdd: Int = 2

const val DISPID_IEPsRemove: Int = 3

const val DISPID_IEPsClear: Int = 4

const val DISPID_IEPsDoesPropertyExist: Int = 5

typealias DISPID_InkExtendedProperty = Int

const val DISPID_IEPGuid: Int = 1

const val DISPID_IEPData: Int = 2

typealias DISPID_InkGesture = Int

const val DISPID_IGId: Int = 0

const val DISPID_IGGetHotPoint: Int = 1

const val DISPID_IGConfidence: Int = 2

typealias DISPID_InkRecoAlternate = Int

const val DISPID_InkRecoAlternate_String: Int = 1

const val DISPID_InkRecoAlternate_LineNumber: Int = 2

const val DISPID_InkRecoAlternate_Baseline: Int = 3

const val DISPID_InkRecoAlternate_Midline: Int = 4

const val DISPID_InkRecoAlternate_Ascender: Int = 5

const val DISPID_InkRecoAlternate_Descender: Int = 6

const val DISPID_InkRecoAlternate_Confidence: Int = 7

const val DISPID_InkRecoAlternate_Strokes: Int = 8

const val DISPID_InkRecoAlternate_GetStrokesFromStrokeRanges: Int = 9

const val DISPID_InkRecoAlternate_GetStrokesFromTextRange: Int = 10

const val DISPID_InkRecoAlternate_GetTextRangeFromStrokes: Int = 11

const val DISPID_InkRecoAlternate_GetPropertyValue: Int = 12

const val DISPID_InkRecoAlternate_LineAlternates: Int = 13

const val DISPID_InkRecoAlternate_ConfidenceAlternates: Int = 14

const val DISPID_InkRecoAlternate_AlternatesWithConstantPropertyValues: Int = 15

typealias DISPID_InkRecoContext = Int

const val DISPID_IRecoCtx_Strokes: Int = 1

const val DISPID_IRecoCtx_CharacterAutoCompletionMode: Int = 2

const val DISPID_IRecoCtx_Factoid: Int = 3

const val DISPID_IRecoCtx_WordList: Int = 4

const val DISPID_IRecoCtx_Recognizer: Int = 5

const val DISPID_IRecoCtx_Guide: Int = 6

const val DISPID_IRecoCtx_Flags: Int = 7

const val DISPID_IRecoCtx_PrefixText: Int = 8

const val DISPID_IRecoCtx_SuffixText: Int = 9

const val DISPID_IRecoCtx_StopRecognition: Int = 10

const val DISPID_IRecoCtx_Clone: Int = 11

const val DISPID_IRecoCtx_Recognize: Int = 12

const val DISPID_IRecoCtx_StopBackgroundRecognition: Int = 13

const val DISPID_IRecoCtx_EndInkInput: Int = 14

const val DISPID_IRecoCtx_BackgroundRecognize: Int = 15

const val DISPID_IRecoCtx_BackgroundRecognizeWithAlternates: Int = 16

const val DISPID_IRecoCtx_IsStringSupported: Int = 17

typealias DISPID_InkRecoContext2 = Int

const val DISPID_IRecoCtx2_EnabledUnicodeRanges: Int = 0

typealias DISPID_InkRecognitionAlternates = Int

const val DISPID_InkRecognitionAlternates_NewEnum: Int = -4

const val DISPID_InkRecognitionAlternates_Item: Int = 0

const val DISPID_InkRecognitionAlternates_Count: Int = 1

const val DISPID_InkRecognitionAlternates_Strokes: Int = 2

typealias DISPID_InkRecognitionEvent = Int

const val DISPID_IRERecognitionWithAlternates: Int = 1

const val DISPID_IRERecognition: Int = 2

typealias DISPID_InkRecognitionResult = Int

const val DISPID_InkRecognitionResult_TopString: Int = 1

const val DISPID_InkRecognitionResult_TopAlternate: Int = 2

const val DISPID_InkRecognitionResult_Strokes: Int = 3

const val DISPID_InkRecognitionResult_TopConfidence: Int = 4

const val DISPID_InkRecognitionResult_AlternatesFromSelection: Int = 5

const val DISPID_InkRecognitionResult_ModifyTopAlternate: Int = 6

const val DISPID_InkRecognitionResult_SetResultOnStrokes: Int = 7

typealias DISPID_InkRecognizer = Int

const val DISPID_RecoClsid: Int = 1

const val DISPID_RecoName: Int = 2

const val DISPID_RecoVendor: Int = 3

const val DISPID_RecoCapabilities: Int = 4

const val DISPID_RecoLanguageID: Int = 5

const val DISPID_RecoPreferredPacketDescription: Int = 6

const val DISPID_RecoCreateRecognizerContext: Int = 7

const val DISPID_RecoSupportedProperties: Int = 8

typealias DISPID_InkRecognizer2 = Int

const val DISPID_RecoId: Int = 0

const val DISPID_RecoUnicodeRanges: Int = 1

typealias DISPID_InkRecognizerGuide = Int

const val DISPID_IRGWritingBox: Int = 1

const val DISPID_IRGDrawnBox: Int = 2

const val DISPID_IRGRows: Int = 3

const val DISPID_IRGColumns: Int = 4

const val DISPID_IRGMidline: Int = 5

const val DISPID_IRGGuideData: Int = 6

typealias DISPID_InkRecognizers = Int

const val DISPID_IRecos_NewEnum: Int = -4

const val DISPID_IRecosItem: Int = 0

const val DISPID_IRecosCount: Int = 1

const val DISPID_IRecosGetDefaultRecognizer: Int = 2

typealias DISPID_InkRectangle = Int

const val DISPID_IRTop: Int = 1

const val DISPID_IRLeft: Int = 2

const val DISPID_IRBottom: Int = 3

const val DISPID_IRRight: Int = 4

const val DISPID_IRGetRectangle: Int = 5

const val DISPID_IRSetRectangle: Int = 6

const val DISPID_IRData: Int = 7

typealias DISPID_InkRenderer = Int

const val DISPID_IRGetViewTransform: Int = 1

const val DISPID_IRSetViewTransform: Int = 2

const val DISPID_IRGetObjectTransform: Int = 3

const val DISPID_IRSetObjectTransform: Int = 4

const val DISPID_IRDraw: Int = 5

const val DISPID_IRDrawStroke: Int = 6

const val DISPID_IRPixelToInkSpace: Int = 7

const val DISPID_IRInkSpaceToPixel: Int = 8

const val DISPID_IRPixelToInkSpaceFromPoints: Int = 9

const val DISPID_IRInkSpaceToPixelFromPoints: Int = 10

const val DISPID_IRMeasure: Int = 11

const val DISPID_IRMeasureStroke: Int = 12

const val DISPID_IRMove: Int = 13

const val DISPID_IRRotate: Int = 14

const val DISPID_IRScale: Int = 15

typealias DISPID_InkStrokeDisp = Int

const val DISPID_ISDInkIndex: Int = 1

const val DISPID_ISDID: Int = 2

const val DISPID_ISDGetBoundingBox: Int = 3

const val DISPID_ISDDrawingAttributes: Int = 4

const val DISPID_ISDFindIntersections: Int = 5

const val DISPID_ISDGetRectangleIntersections: Int = 6

const val DISPID_ISDClip: Int = 7

const val DISPID_ISDHitTestCircle: Int = 8

const val DISPID_ISDNearestPoint: Int = 9

const val DISPID_ISDSplit: Int = 10

const val DISPID_ISDExtendedProperties: Int = 11

const val DISPID_ISDInk: Int = 12

const val DISPID_ISDBezierPoints: Int = 13

const val DISPID_ISDPolylineCusps: Int = 14

const val DISPID_ISDBezierCusps: Int = 15

const val DISPID_ISDSelfIntersections: Int = 16

const val DISPID_ISDPacketCount: Int = 17

const val DISPID_ISDPacketSize: Int = 18

const val DISPID_ISDPacketDescription: Int = 19

const val DISPID_ISDDeleted: Int = 20

const val DISPID_ISDGetPacketDescriptionPropertyMetrics: Int = 21

const val DISPID_ISDGetPoints: Int = 22

const val DISPID_ISDSetPoints: Int = 23

const val DISPID_ISDGetPacketData: Int = 24

const val DISPID_ISDGetPacketValuesByProperty: Int = 25

const val DISPID_ISDSetPacketValuesByProperty: Int = 26

const val DISPID_ISDGetFlattenedBezierPoints: Int = 27

const val DISPID_ISDScaleToRectangle: Int = 28

const val DISPID_ISDTransform: Int = 29

const val DISPID_ISDMove: Int = 30

const val DISPID_ISDRotate: Int = 31

const val DISPID_ISDShear: Int = 32

const val DISPID_ISDScale: Int = 33

typealias DISPID_InkStrokes = Int

const val DISPID_ISs_NewEnum: Int = -4

const val DISPID_ISsItem: Int = 0

const val DISPID_ISsCount: Int = 1

const val DISPID_ISsValid: Int = 2

const val DISPID_ISsInk: Int = 3

const val DISPID_ISsAdd: Int = 4

const val DISPID_ISsAddStrokes: Int = 5

const val DISPID_ISsRemove: Int = 6

const val DISPID_ISsRemoveStrokes: Int = 7

const val DISPID_ISsToString: Int = 8

const val DISPID_ISsModifyDrawingAttributes: Int = 9

const val DISPID_ISsGetBoundingBox: Int = 10

const val DISPID_ISsScaleToRectangle: Int = 11

const val DISPID_ISsTransform: Int = 12

const val DISPID_ISsMove: Int = 13

const val DISPID_ISsRotate: Int = 14

const val DISPID_ISsShear: Int = 15

const val DISPID_ISsScale: Int = 16

const val DISPID_ISsClip: Int = 17

const val DISPID_ISsRecognitionResult: Int = 18

const val DISPID_ISsRemoveRecognitionResult: Int = 19

typealias DISPID_InkTablet = Int

const val DISPID_ITName: Int = 0

const val DISPID_ITPlugAndPlayId: Int = 1

const val DISPID_ITPropertyMetrics: Int = 2

const val DISPID_ITIsPacketPropertySupported: Int = 3

const val DISPID_ITMaximumInputRectangle: Int = 4

const val DISPID_ITHardwareCapabilities: Int = 5

typealias DISPID_InkTablet2 = Int

const val DISPID_IT2DeviceKind: Int = 0

typealias DISPID_InkTablet3 = Int

const val DISPID_IT3IsMultiTouch: Int = 0

const val DISPID_IT3MaximumCursors: Int = 1

typealias DISPID_InkTablets = Int

const val DISPID_ITs_NewEnum: Int = -4

const val DISPID_ITsItem: Int = 0

const val DISPID_ITsDefaultTablet: Int = 1

const val DISPID_ITsCount: Int = 2

const val DISPID_ITsIsPacketPropertySupported: Int = 3

typealias DISPID_InkTransform = Int

const val DISPID_ITReset: Int = 1

const val DISPID_ITTranslate: Int = 2

const val DISPID_ITRotate: Int = 3

const val DISPID_ITReflect: Int = 4

const val DISPID_ITShear: Int = 5

const val DISPID_ITScale: Int = 6

const val DISPID_ITeM11: Int = 7

const val DISPID_ITeM12: Int = 8

const val DISPID_ITeM21: Int = 9

const val DISPID_ITeM22: Int = 10

const val DISPID_ITeDx: Int = 11

const val DISPID_ITeDy: Int = 12

const val DISPID_ITGetTransform: Int = 13

const val DISPID_ITSetTransform: Int = 14

const val DISPID_ITData: Int = 15

typealias DISPID_InkWordList = Int

const val DISPID_InkWordList_AddWord: Int = 0

const val DISPID_InkWordList_RemoveWord: Int = 1

const val DISPID_InkWordList_Merge: Int = 2

typealias DISPID_InkWordList2 = Int

const val DISPID_InkWordList2_AddWords: Int = 3

typealias DISPID_MathInputControlEvents = Int

const val DISPID_MICInsert: Int = 0

const val DISPID_MICClose: Int = 1

const val DISPID_MICPaint: Int = 2

const val DISPID_MICClear: Int = 3

typealias DISPID_PenInputPanel = Int

const val DISPID_PIPAttachedEditWindow: Int = 0

const val DISPID_PIPFactoid: Int = 1

const val DISPID_PIPCurrentPanel: Int = 2

const val DISPID_PIPDefaultPanel: Int = 3

const val DISPID_PIPVisible: Int = 4

const val DISPID_PIPTop: Int = 5

const val DISPID_PIPLeft: Int = 6

const val DISPID_PIPWidth: Int = 7

const val DISPID_PIPHeight: Int = 8

const val DISPID_PIPMoveTo: Int = 9

const val DISPID_PIPCommitPendingInput: Int = 10

const val DISPID_PIPRefresh: Int = 11

const val DISPID_PIPBusy: Int = 12

const val DISPID_PIPVerticalOffset: Int = 13

const val DISPID_PIPHorizontalOffset: Int = 14

const val DISPID_PIPEnableTsf: Int = 15

const val DISPID_PIPAutoShow: Int = 16

typealias DISPID_PenInputPanelEvents = Int

const val DISPID_PIPEVisibleChanged: Int = 0

const val DISPID_PIPEPanelChanged: Int = 1

const val DISPID_PIPEInputFailed: Int = 2

const val DISPID_PIPEPanelMoving: Int = 3

typealias DISPID_StrokeEvent = Int

const val DISPID_SEStrokesAdded: Int = 1

const val DISPID_SEStrokesRemoved: Int = 2

class DYNAMIC_RENDERER_CACHED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var strokeId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dynamicRenderer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

val DynamicRenderer: CValue<GUID> get() = guidOf(0xecd32aeau, 0x746fu, 0x4dcbu, 0xbf68082757faff18uL)

typealias EventMask = Int

const val EventMask_InPlaceStateChanging: Int = 1

const val EventMask_InPlaceStateChanged: Int = 2

const val EventMask_InPlaceSizeChanging: Int = 4

const val EventMask_InPlaceSizeChanged: Int = 8

const val EventMask_InputAreaChanging: Int = 16

const val EventMask_InputAreaChanged: Int = 32

const val EventMask_CorrectionModeChanging: Int = 64

const val EventMask_CorrectionModeChanged: Int = 128

const val EventMask_InPlaceVisibilityChanging: Int = 256

const val EventMask_InPlaceVisibilityChanged: Int = 512

const val EventMask_TextInserting: Int = 1024

const val EventMask_TextInserted: Int = 2048

const val EventMask_All: Int = 4095

typealias FLICKACTION_COMMANDCODE = Int

const val FLICKACTION_COMMANDCODE_NULL: Int = 0

const val FLICKACTION_COMMANDCODE_SCROLL: Int = 1

const val FLICKACTION_COMMANDCODE_APPCOMMAND: Int = 2

const val FLICKACTION_COMMANDCODE_CUSTOMKEY: Int = 3

const val FLICKACTION_COMMANDCODE_KEYMODIFIER: Int = 4

typealias FLICKDIRECTION = Int

const val FLICKDIRECTION_MIN: Int = 0

const val FLICKDIRECTION_RIGHT: Int = 0

const val FLICKDIRECTION_UPRIGHT: Int = 1

const val FLICKDIRECTION_UP: Int = 2

const val FLICKDIRECTION_UPLEFT: Int = 3

const val FLICKDIRECTION_LEFT: Int = 4

const val FLICKDIRECTION_DOWNLEFT: Int = 5

const val FLICKDIRECTION_DOWN: Int = 6

const val FLICKDIRECTION_DOWNRIGHT: Int = 7

const val FLICKDIRECTION_INVALID: Int = 8

typealias FLICKMODE = Int

const val FLICKMODE_MIN: Int = 0

const val FLICKMODE_OFF: Int = 0

const val FLICKMODE_ON: Int = 1

const val FLICKMODE_LEARNING: Int = 2

const val FLICKMODE_MAX: Int = 2

const val FLICKMODE_DEFAULT: Int = 1

class FLICK_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class FLICK_POINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class GESTURE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var gestureId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var recoConfidence: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var strokeCount: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias GET_DANDIDATE_FLAGS = Int

const val TCF_ALLOW_RECOGNITION: Int = 1

const val TCF_FORCE_RECOGNITION: Int = 2

val GestureRecognizer: CValue<GUID> get() = guidOf(0xea30c654u, 0xc62cu, 0x441fu, 0xac0095f9a196782cuL)

typealias HRECOALT = COpaquePointer?

typealias HRECOCONTEXT = COpaquePointer?

typealias HRECOGNIZER = COpaquePointer?

typealias HRECOLATTICE = COpaquePointer?

typealias HRECOWORDLIST = COpaquePointer?

val HandwrittenTextInsertion: CValue<GUID> get() = guidOf(0x9f074ee2u, 0xe6e9u, 0x4d8au, 0xa047eb5b5c3c55dauL)

private fun abiIDynamicRenderer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDynamicRenderer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIDynamicRenderer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_10(self: COpaquePointer?, a0: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIDynamicRenderer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDynamicRenderer_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDynamicRenderer_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDynamicRenderer_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDynamicRenderer_17(self: COpaquePointer?, a0: ULong): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IDynamicRenderer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Enabled(bEnabled: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_3(ptr, bEnabled))
    fun get_Enabled(bEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(bEnabled?.getPointer(this)) }
    fun put_Enabled(bEnabled: Int): Int = checkHresult(abiIDynamicRenderer_4(ptr, bEnabled))
    fun get_HWND(hwnd: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_5(ptr, hwnd))
    fun get_HWND(hwnd: CValuesRef<*>?): Int = memScoped { get_HWND(hwnd?.getPointer(this)) }
    fun put_HWND(hwnd: ULong): Int = checkHresult(abiIDynamicRenderer_6(ptr, hwnd))
    fun get_ClipRectangle(prcClipRect: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_7(ptr, prcClipRect))
    fun get_ClipRectangle(prcClipRect: CValuesRef<*>?): Int = memScoped { get_ClipRectangle(prcClipRect?.getPointer(this)) }
    fun put_ClipRectangle(prcClipRect: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_8(ptr, prcClipRect))
    fun put_ClipRectangle(prcClipRect: CValuesRef<*>?): Int = memScoped { put_ClipRectangle(prcClipRect?.getPointer(this)) }
    fun get_ClipRegion(phClipRgn: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_9(ptr, phClipRgn))
    fun get_ClipRegion(phClipRgn: CValuesRef<*>?): Int = memScoped { get_ClipRegion(phClipRgn?.getPointer(this)) }
    fun put_ClipRegion(hClipRgn: ULong): Int = checkHresult(abiIDynamicRenderer_10(ptr, hClipRgn))
    fun get_DrawingAttributes(ppiDA: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_11(ptr, ppiDA))
    fun get_DrawingAttributes(ppiDA: CValuesRef<*>?): Int = memScoped { get_DrawingAttributes(ppiDA?.getPointer(this)) }
    fun putref_DrawingAttributes(piDA: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_12(ptr, piDA))
    fun putref_DrawingAttributes(piDA: CValuesRef<*>?): Int = memScoped { putref_DrawingAttributes(piDA?.getPointer(this)) }
    fun get_DataCacheEnabled(pfCacheData: CPointer<*>?): Int = checkHresult(abiIDynamicRenderer_13(ptr, pfCacheData))
    fun get_DataCacheEnabled(pfCacheData: CValuesRef<*>?): Int = memScoped { get_DataCacheEnabled(pfCacheData?.getPointer(this)) }
    fun put_DataCacheEnabled(fCacheData: Int): Int = checkHresult(abiIDynamicRenderer_14(ptr, fCacheData))
    fun ReleaseCachedData(strokeId: UInt): Int = checkHresult(abiIDynamicRenderer_15(ptr, strokeId))
    fun Refresh(): Int = checkHresult(abiIDynamicRenderer_16(ptr))
    fun Draw(hDC: ULong): Int = checkHresult(abiIDynamicRenderer_17(ptr, hDC))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa079468eu, 0x7165u, 0x46f9u, 0xb7af98ad01a93009uL)
    }
}

interface IDynamicRendererImpl {
    fun get_Enabled(bEnabled: COpaquePointer?): Int
    fun put_Enabled(bEnabled: Int): Int
    fun get_HWND(hwnd: COpaquePointer?): Int
    fun put_HWND(hwnd: ULong): Int
    fun get_ClipRectangle(prcClipRect: COpaquePointer?): Int
    fun put_ClipRectangle(prcClipRect: COpaquePointer?): Int
    fun get_ClipRegion(phClipRgn: COpaquePointer?): Int
    fun put_ClipRegion(hClipRgn: ULong): Int
    fun get_DrawingAttributes(ppiDA: COpaquePointer?): Int
    fun putref_DrawingAttributes(piDA: COpaquePointer?): Int
    fun get_DataCacheEnabled(pfCacheData: COpaquePointer?): Int
    fun put_DataCacheEnabled(fCacheData: Int): Int
    fun ReleaseCachedData(strokeId: UInt): Int
    fun Refresh(): Int
    fun Draw(hDC: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa079468eu, 0x7165u, 0x46f9u, 0xb7af98ad01a93009uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa079468eu, 0x7165u, 0x46f9u, 0xb7af98ad01a93009uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDynamicRendererImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).get_HWND(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDynamicRendererImpl).put_HWND(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).get_ClipRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).put_ClipRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).get_ClipRegion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDynamicRendererImpl).put_ClipRegion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).get_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).putref_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).get_DataCacheEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDynamicRendererImpl).put_DataCacheEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDynamicRendererImpl).ReleaseCachedData(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDynamicRendererImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDynamicRendererImpl).Draw(a0) } },
            ))
        }
    }
}

class IEC_GESTUREINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var Cursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Strokes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Gestures: windows.win32.system.variant.VARIANT get() = memberAt(40L)
}

class IEC_RECOGNITIONRESULTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var RecognitionResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class IEC_STROKEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var Cursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Stroke: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

private fun abiIGestureRecognizer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_6_71252(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_7_71253(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGestureRecognizer_8_71254(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IGestureRecognizer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Enabled(pfEnabled: CPointer<*>?): Int = checkHresult(abiIGestureRecognizer_3(ptr, pfEnabled))
    fun get_Enabled(pfEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pfEnabled?.getPointer(this)) }
    fun put_Enabled(fEnabled: Int): Int = checkHresult(abiIGestureRecognizer_4(ptr, fEnabled))
    fun get_MaxStrokeCount(pcStrokes: CPointer<*>?): Int = checkHresult(abiIGestureRecognizer_5(ptr, pcStrokes))
    fun get_MaxStrokeCount(pcStrokes: CValuesRef<*>?): Int = memScoped { get_MaxStrokeCount(pcStrokes?.getPointer(this)) }
    fun put_MaxStrokeCount(cStrokes: Int): Int = checkHresult(abiIGestureRecognizer_6_71252(ptr, cStrokes))
    fun EnableGestures(cGestures: UInt, pGestures: CPointer<*>?): Int = checkHresult(abiIGestureRecognizer_7_71253(ptr, cGestures, pGestures))
    fun EnableGestures(cGestures: UInt, pGestures: CValuesRef<*>?): Int = memScoped { EnableGestures(cGestures, pGestures?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIGestureRecognizer_8_71254(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae9ef86bu, 0x7054u, 0x45e3u, 0xae223174dc8811b7uL)
    }
}

interface IGestureRecognizerImpl {
    fun get_Enabled(pfEnabled: COpaquePointer?): Int
    fun put_Enabled(fEnabled: Int): Int
    fun get_MaxStrokeCount(pcStrokes: COpaquePointer?): Int
    fun put_MaxStrokeCount(cStrokes: Int): Int
    fun EnableGestures(cGestures: UInt, pGestures: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae9ef86bu, 0x7054u, 0x45e3u, 0xae223174dc8811b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae9ef86bu, 0x7054u, 0x45e3u, 0xae223174dc8811b7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGestureRecognizerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGestureRecognizerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGestureRecognizerImpl).get_MaxStrokeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGestureRecognizerImpl).put_MaxStrokeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGestureRecognizerImpl).EnableGestures(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGestureRecognizerImpl).Reset() } },
            ))
        }
    }
}

private fun abiIHandwrittenTextInsertion_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIHandwrittenTextInsertion_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class IHandwrittenTextInsertion(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InsertRecognitionResultsArray(psaAlternates: CPointer<*>?, locale: UInt, fAlternateContainsAutoSpacingInformation: Int): Int = checkHresult(abiIHandwrittenTextInsertion_3(ptr, psaAlternates, locale, fAlternateContainsAutoSpacingInformation))
    fun InsertRecognitionResultsArray(psaAlternates: CValuesRef<*>?, locale: UInt, fAlternateContainsAutoSpacingInformation: Int): Int = memScoped { InsertRecognitionResultsArray(psaAlternates?.getPointer(this), locale, fAlternateContainsAutoSpacingInformation) }
    fun InsertInkRecognitionResult(pIInkRecoResult: CPointer<*>?, locale: UInt, fAlternateContainsAutoSpacingInformation: Int): Int = checkHresult(abiIHandwrittenTextInsertion_4(ptr, pIInkRecoResult, locale, fAlternateContainsAutoSpacingInformation))
    fun InsertInkRecognitionResult(pIInkRecoResult: CValuesRef<*>?, locale: UInt, fAlternateContainsAutoSpacingInformation: Int): Int = memScoped { InsertInkRecognitionResult(pIInkRecoResult?.getPointer(this), locale, fAlternateContainsAutoSpacingInformation) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56fdea97u, 0xecd6u, 0x43e7u, 0xaa3a816be7785860uL)
    }
}

interface IHandwrittenTextInsertionImpl {
    fun InsertRecognitionResultsArray(psaAlternates: COpaquePointer?, locale: UInt, fAlternateContainsAutoSpacingInformation: Int): Int
    fun InsertInkRecognitionResult(pIInkRecoResult: COpaquePointer?, locale: UInt, fAlternateContainsAutoSpacingInformation: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56fdea97u, 0xecd6u, 0x43e7u, 0xaa3a816be7785860uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56fdea97u, 0xecd6u, 0x43e7u, 0xaa3a816be7785860uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IHandwrittenTextInsertionImpl).InsertRecognitionResultsArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IHandwrittenTextInsertionImpl).InsertInkRecognitionResult(a0, a1, a2) } },
            ))
        }
    }
}

open class IInk(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f8e511u, 0x43a1u, 0x11d3u, 0x8bb60080c7d6bad5uL)
    }
}

interface IInkImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f8e511u, 0x43a1u, 0x11d3u, 0x8bb60080c7d6bad5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f8e511u, 0x43a1u, 0x11d3u, 0x8bb60080c7d6bad5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIInkCollector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkCollector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkCollector_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkCollector_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkCollector_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkCollector_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_25(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkCollector_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkCollector_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkCollector_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkCollector_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_38(self: COpaquePointer?, a0: Short): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkCollector_39(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 39).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIInkCollector_40(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkCollector_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_43(self: COpaquePointer?, a0: Short): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkCollector_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCollector_45(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkCollector_46(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IInkCollector(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_hWnd(CurrentWindow: CPointer<*>?): Int = checkHresult(abiIInkCollector_7(ptr, CurrentWindow))
    fun get_hWnd(CurrentWindow: CValuesRef<*>?): Int = memScoped { get_hWnd(CurrentWindow?.getPointer(this)) }
    fun put_hWnd(NewWindow: Long): Int = checkHresult(abiIInkCollector_8(ptr, NewWindow))
    fun get_Enabled(Collecting: CPointer<*>?): Int = checkHresult(abiIInkCollector_9(ptr, Collecting))
    fun get_Enabled(Collecting: CValuesRef<*>?): Int = memScoped { get_Enabled(Collecting?.getPointer(this)) }
    fun put_Enabled(Collecting: Short): Int = checkHresult(abiIInkCollector_10(ptr, Collecting))
    fun get_DefaultDrawingAttributes(CurrentAttributes: CPointer<*>?): Int = checkHresult(abiIInkCollector_11(ptr, CurrentAttributes))
    fun get_DefaultDrawingAttributes(CurrentAttributes: CValuesRef<*>?): Int = memScoped { get_DefaultDrawingAttributes(CurrentAttributes?.getPointer(this)) }
    fun putref_DefaultDrawingAttributes(NewAttributes: CPointer<*>?): Int = checkHresult(abiIInkCollector_12(ptr, NewAttributes))
    fun putref_DefaultDrawingAttributes(NewAttributes: CValuesRef<*>?): Int = memScoped { putref_DefaultDrawingAttributes(NewAttributes?.getPointer(this)) }
    fun get_Renderer(CurrentInkRenderer: CPointer<*>?): Int = checkHresult(abiIInkCollector_13(ptr, CurrentInkRenderer))
    fun get_Renderer(CurrentInkRenderer: CValuesRef<*>?): Int = memScoped { get_Renderer(CurrentInkRenderer?.getPointer(this)) }
    fun putref_Renderer(NewInkRenderer: CPointer<*>?): Int = checkHresult(abiIInkCollector_14(ptr, NewInkRenderer))
    fun putref_Renderer(NewInkRenderer: CValuesRef<*>?): Int = memScoped { putref_Renderer(NewInkRenderer?.getPointer(this)) }
    fun get_Ink(Ink: CPointer<*>?): Int = checkHresult(abiIInkCollector_15(ptr, Ink))
    fun get_Ink(Ink: CValuesRef<*>?): Int = memScoped { get_Ink(Ink?.getPointer(this)) }
    fun putref_Ink(NewInk: CPointer<*>?): Int = checkHresult(abiIInkCollector_16(ptr, NewInk))
    fun putref_Ink(NewInk: CValuesRef<*>?): Int = memScoped { putref_Ink(NewInk?.getPointer(this)) }
    fun get_AutoRedraw(AutoRedraw: CPointer<*>?): Int = checkHresult(abiIInkCollector_17(ptr, AutoRedraw))
    fun get_AutoRedraw(AutoRedraw: CValuesRef<*>?): Int = memScoped { get_AutoRedraw(AutoRedraw?.getPointer(this)) }
    fun put_AutoRedraw(AutoRedraw: Short): Int = checkHresult(abiIInkCollector_18(ptr, AutoRedraw))
    fun get_CollectingInk(Collecting: CPointer<*>?): Int = checkHresult(abiIInkCollector_19(ptr, Collecting))
    fun get_CollectingInk(Collecting: CValuesRef<*>?): Int = memScoped { get_CollectingInk(Collecting?.getPointer(this)) }
    fun get_CollectionMode(Mode: CPointer<*>?): Int = checkHresult(abiIInkCollector_20(ptr, Mode))
    fun get_CollectionMode(Mode: CValuesRef<*>?): Int = memScoped { get_CollectionMode(Mode?.getPointer(this)) }
    fun put_CollectionMode(Mode: Int): Int = checkHresult(abiIInkCollector_21(ptr, Mode))
    fun get_DynamicRendering(Enabled: CPointer<*>?): Int = checkHresult(abiIInkCollector_22(ptr, Enabled))
    fun get_DynamicRendering(Enabled: CValuesRef<*>?): Int = memScoped { get_DynamicRendering(Enabled?.getPointer(this)) }
    fun put_DynamicRendering(Enabled: Short): Int = checkHresult(abiIInkCollector_23(ptr, Enabled))
    fun get_DesiredPacketDescription(PacketGuids: CPointer<*>?): Int = checkHresult(abiIInkCollector_24(ptr, PacketGuids))
    fun get_DesiredPacketDescription(PacketGuids: CValuesRef<*>?): Int = memScoped { get_DesiredPacketDescription(PacketGuids?.getPointer(this)) }
    fun put_DesiredPacketDescription(PacketGuids: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkCollector_25(ptr, PacketGuids))
    fun get_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkCollector_26(ptr, MouseIcon))
    fun get_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { get_MouseIcon(MouseIcon?.getPointer(this)) }
    fun put_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkCollector_27(ptr, MouseIcon))
    fun put_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { put_MouseIcon(MouseIcon?.getPointer(this)) }
    fun putref_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkCollector_28(ptr, MouseIcon))
    fun putref_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { putref_MouseIcon(MouseIcon?.getPointer(this)) }
    fun get_MousePointer(MousePointer: CPointer<*>?): Int = checkHresult(abiIInkCollector_29(ptr, MousePointer))
    fun get_MousePointer(MousePointer: CValuesRef<*>?): Int = memScoped { get_MousePointer(MousePointer?.getPointer(this)) }
    fun put_MousePointer(MousePointer: Int): Int = checkHresult(abiIInkCollector_30(ptr, MousePointer))
    fun get_Cursors(Cursors: CPointer<*>?): Int = checkHresult(abiIInkCollector_31(ptr, Cursors))
    fun get_Cursors(Cursors: CValuesRef<*>?): Int = memScoped { get_Cursors(Cursors?.getPointer(this)) }
    fun get_MarginX(MarginX: CPointer<*>?): Int = checkHresult(abiIInkCollector_32(ptr, MarginX))
    fun get_MarginX(MarginX: CValuesRef<*>?): Int = memScoped { get_MarginX(MarginX?.getPointer(this)) }
    fun put_MarginX(MarginX: Int): Int = checkHresult(abiIInkCollector_33(ptr, MarginX))
    fun get_MarginY(MarginY: CPointer<*>?): Int = checkHresult(abiIInkCollector_34(ptr, MarginY))
    fun get_MarginY(MarginY: CValuesRef<*>?): Int = memScoped { get_MarginY(MarginY?.getPointer(this)) }
    fun put_MarginY(MarginY: Int): Int = checkHresult(abiIInkCollector_35(ptr, MarginY))
    fun get_Tablet(SingleTablet: CPointer<*>?): Int = checkHresult(abiIInkCollector_36(ptr, SingleTablet))
    fun get_Tablet(SingleTablet: CValuesRef<*>?): Int = memScoped { get_Tablet(SingleTablet?.getPointer(this)) }
    fun get_SupportHighContrastInk(Support: CPointer<*>?): Int = checkHresult(abiIInkCollector_37(ptr, Support))
    fun get_SupportHighContrastInk(Support: CValuesRef<*>?): Int = memScoped { get_SupportHighContrastInk(Support?.getPointer(this)) }
    fun put_SupportHighContrastInk(Support: Short): Int = checkHresult(abiIInkCollector_38(ptr, Support))
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int = checkHresult(abiIInkCollector_39(ptr, Gesture, Listen))
    fun GetGestureStatus(Gesture: Int, Listening: CPointer<*>?): Int = checkHresult(abiIInkCollector_40(ptr, Gesture, Listening))
    fun GetGestureStatus(Gesture: Int, Listening: CValuesRef<*>?): Int = memScoped { GetGestureStatus(Gesture, Listening?.getPointer(this)) }
    fun GetWindowInputRectangle(WindowInputRectangle: CPointer<*>?): Int = checkHresult(abiIInkCollector_41(ptr, WindowInputRectangle))
    fun GetWindowInputRectangle(WindowInputRectangle: CValuesRef<*>?): Int = memScoped { GetWindowInputRectangle(WindowInputRectangle?.getPointer(this)) }
    fun SetWindowInputRectangle(WindowInputRectangle: CPointer<*>?): Int = checkHresult(abiIInkCollector_42(ptr, WindowInputRectangle))
    fun SetWindowInputRectangle(WindowInputRectangle: CValuesRef<*>?): Int = memScoped { SetWindowInputRectangle(WindowInputRectangle?.getPointer(this)) }
    fun SetAllTabletsMode(UseMouseForInput: Short): Int = checkHresult(abiIInkCollector_43(ptr, UseMouseForInput))
    fun SetSingleTabletIntegratedMode(Tablet: CPointer<*>?): Int = checkHresult(abiIInkCollector_44(ptr, Tablet))
    fun SetSingleTabletIntegratedMode(Tablet: CValuesRef<*>?): Int = memScoped { SetSingleTabletIntegratedMode(Tablet?.getPointer(this)) }
    fun GetEventInterest(EventId: Int, Listen: CPointer<*>?): Int = checkHresult(abiIInkCollector_45(ptr, EventId, Listen))
    fun GetEventInterest(EventId: Int, Listen: CValuesRef<*>?): Int = memScoped { GetEventInterest(EventId, Listen?.getPointer(this)) }
    fun SetEventInterest(EventId: Int, Listen: Short): Int = checkHresult(abiIInkCollector_46(ptr, EventId, Listen))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f060b5u, 0x8b1fu, 0x4a7cu, 0x89ec880692588a4fuL)
    }
}

interface IInkCollectorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_hWnd(CurrentWindow: COpaquePointer?): Int
    fun put_hWnd(NewWindow: Long): Int
    fun get_Enabled(Collecting: COpaquePointer?): Int
    fun put_Enabled(Collecting: Short): Int
    fun get_DefaultDrawingAttributes(CurrentAttributes: COpaquePointer?): Int
    fun putref_DefaultDrawingAttributes(NewAttributes: COpaquePointer?): Int
    fun get_Renderer(CurrentInkRenderer: COpaquePointer?): Int
    fun putref_Renderer(NewInkRenderer: COpaquePointer?): Int
    fun get_Ink(Ink: COpaquePointer?): Int
    fun putref_Ink(NewInk: COpaquePointer?): Int
    fun get_AutoRedraw(AutoRedraw: COpaquePointer?): Int
    fun put_AutoRedraw(AutoRedraw: Short): Int
    fun get_CollectingInk(Collecting: COpaquePointer?): Int
    fun get_CollectionMode(Mode: COpaquePointer?): Int
    fun put_CollectionMode(Mode: Int): Int
    fun get_DynamicRendering(Enabled: COpaquePointer?): Int
    fun put_DynamicRendering(Enabled: Short): Int
    fun get_DesiredPacketDescription(PacketGuids: COpaquePointer?): Int
    fun get_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun put_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun putref_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun get_MousePointer(MousePointer: COpaquePointer?): Int
    fun put_MousePointer(MousePointer: Int): Int
    fun get_Cursors(Cursors: COpaquePointer?): Int
    fun get_MarginX(MarginX: COpaquePointer?): Int
    fun put_MarginX(MarginX: Int): Int
    fun get_MarginY(MarginY: COpaquePointer?): Int
    fun put_MarginY(MarginY: Int): Int
    fun get_Tablet(SingleTablet: COpaquePointer?): Int
    fun get_SupportHighContrastInk(Support: COpaquePointer?): Int
    fun put_SupportHighContrastInk(Support: Short): Int
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int
    fun GetGestureStatus(Gesture: Int, Listening: COpaquePointer?): Int
    fun GetWindowInputRectangle(WindowInputRectangle: COpaquePointer?): Int
    fun SetWindowInputRectangle(WindowInputRectangle: COpaquePointer?): Int
    fun SetAllTabletsMode(UseMouseForInput: Short): Int
    fun SetSingleTabletIntegratedMode(Tablet: COpaquePointer?): Int
    fun GetEventInterest(EventId: Int, Listen: COpaquePointer?): Int
    fun SetEventInterest(EventId: Int, Listen: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f060b5u, 0x8b1fu, 0x4a7cu, 0x89ec880692588a4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0f060b5u, 0x8b1fu, 0x4a7cu, 0x89ec880692588a4fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_hWnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IInkCollectorImpl).put_hWnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkCollectorImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_DefaultDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).putref_DefaultDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_Renderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).putref_Renderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).putref_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_AutoRedraw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkCollectorImpl).put_AutoRedraw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_CollectingInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_CollectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkCollectorImpl).put_CollectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_DynamicRendering(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkCollectorImpl).put_DynamicRendering(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_DesiredPacketDescription(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).put_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).putref_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkCollectorImpl).put_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_Cursors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_MarginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkCollectorImpl).put_MarginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_MarginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkCollectorImpl).put_MarginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_Tablet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).get_SupportHighContrastInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkCollectorImpl).put_SupportHighContrastInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkCollectorImpl).SetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).GetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).GetWindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).SetWindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkCollectorImpl).SetAllTabletsMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).SetSingleTabletIntegratedMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkCollectorImpl).GetEventInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkCollectorImpl).SetEventInterest(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkCursor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkCursor(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiIInkCursor_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiIInkCursor_8(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun get_Inverted(Status: CPointer<*>?): Int = checkHresult(abiIInkCursor_9(ptr, Status))
    fun get_Inverted(Status: CValuesRef<*>?): Int = memScoped { get_Inverted(Status?.getPointer(this)) }
    fun get_DrawingAttributes(Attributes: CPointer<*>?): Int = checkHresult(abiIInkCursor_10(ptr, Attributes))
    fun get_DrawingAttributes(Attributes: CValuesRef<*>?): Int = memScoped { get_DrawingAttributes(Attributes?.getPointer(this)) }
    fun putref_DrawingAttributes(Attributes: CPointer<*>?): Int = checkHresult(abiIInkCursor_11(ptr, Attributes))
    fun putref_DrawingAttributes(Attributes: CValuesRef<*>?): Int = memScoped { putref_DrawingAttributes(Attributes?.getPointer(this)) }
    fun get_Tablet(Tablet: CPointer<*>?): Int = checkHresult(abiIInkCursor_12(ptr, Tablet))
    fun get_Tablet(Tablet: CValuesRef<*>?): Int = memScoped { get_Tablet(Tablet?.getPointer(this)) }
    fun get_Buttons(Buttons: CPointer<*>?): Int = checkHresult(abiIInkCursor_13(ptr, Buttons))
    fun get_Buttons(Buttons: CValuesRef<*>?): Int = memScoped { get_Buttons(Buttons?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad30c630u, 0x40c5u, 0x4350u, 0x84059c71012fc558uL)
    }
}

interface IInkCursorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Id(Id: COpaquePointer?): Int
    fun get_Inverted(Status: COpaquePointer?): Int
    fun get_DrawingAttributes(Attributes: COpaquePointer?): Int
    fun putref_DrawingAttributes(Attributes: COpaquePointer?): Int
    fun get_Tablet(Tablet: COpaquePointer?): Int
    fun get_Buttons(Buttons: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad30c630u, 0x40c5u, 0x4350u, 0x84059c71012fc558uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad30c630u, 0x40c5u, 0x4350u, 0x84059c71012fc558uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).get_Inverted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).get_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).putref_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).get_Tablet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorImpl).get_Buttons(a0) } },
            ))
        }
    }
}

private fun abiIInkCursorButton_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursorButton_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursorButton_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkCursorButton(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiIInkCursorButton_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiIInkCursorButton_8(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun get_State(CurrentState: CPointer<*>?): Int = checkHresult(abiIInkCursorButton_9(ptr, CurrentState))
    fun get_State(CurrentState: CValuesRef<*>?): Int = memScoped { get_State(CurrentState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ef9417u, 0x1d59u, 0x49b2u, 0xa13c702c85430894uL)
    }
}

interface IInkCursorButtonImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Id(Id: COpaquePointer?): Int
    fun get_State(CurrentState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ef9417u, 0x1d59u, 0x49b2u, 0xa13c702c85430894uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85ef9417u, 0x1d59u, 0x49b2u, 0xa13c702c85430894uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonImpl).get_State(a0) } },
            ))
        }
    }
}

private fun abiIInkCursorButtons_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursorButtons_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursorButtons_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class IInkCursorButtons(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkCursorButtons_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkCursorButtons_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun Item(Identifier: CValue<windows.win32.system.variant.VARIANT>, Button: CPointer<*>?): Int = checkHresult(abiIInkCursorButtons_9(ptr, Identifier, Button))
    fun Item(Identifier: CValue<windows.win32.system.variant.VARIANT>, Button: CValuesRef<*>?): Int = memScoped { Item(Identifier, Button?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3671cc40u, 0xb624u, 0x4671u, 0x9fa0db119d952d54uL)
    }
}

interface IInkCursorButtonsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3671cc40u, 0xb624u, 0x4671u, 0x9fa0db119d952d54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3671cc40u, 0xb624u, 0x4671u, 0x9fa0db119d952d54uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorButtonsImpl).get__NewEnum(a0) } },
                null,
            ))
        }
    }
}

private fun abiIInkCursors_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursors_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCursors_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInkCursors(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkCursors_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkCursors_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun Item(Index: Int, Cursor: CPointer<*>?): Int = checkHresult(abiIInkCursors_9(ptr, Index, Cursor))
    fun Item(Index: Int, Cursor: CValuesRef<*>?): Int = memScoped { Item(Index, Cursor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa248c1acu, 0xc698u, 0x4e06u, 0x9e5cd57f77c7e647uL)
    }
}

interface IInkCursorsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun Item(Index: Int, Cursor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa248c1acu, 0xc698u, 0x4e06u, 0x9e5cd57f77c7e647uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa248c1acu, 0xc698u, 0x4e06u, 0x9e5cd57f77c7e647uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkCursorsImpl).Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkCustomStrokes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCustomStrokes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkCustomStrokes_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIInkCustomStrokes_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkCustomStrokes_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkCustomStrokes_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkCustomStrokes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkCustomStrokes_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkCustomStrokes_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun Item(Identifier: CValue<windows.win32.system.variant.VARIANT>, Strokes: CPointer<*>?): Int = checkHresult(abiIInkCustomStrokes_9(ptr, Identifier, Strokes))
    fun Item(Identifier: CValue<windows.win32.system.variant.VARIANT>, Strokes: CValuesRef<*>?): Int = memScoped { Item(Identifier, Strokes?.getPointer(this)) }
    fun Add(Name: CPointer<*>?, Strokes: CPointer<*>?): Int = checkHresult(abiIInkCustomStrokes_10(ptr, Name, Strokes))
    fun Add(Name: CValuesRef<*>?, Strokes: CValuesRef<*>?): Int = memScoped { Add(Name?.getPointer(this), Strokes?.getPointer(this)) }
    fun Remove(Identifier: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkCustomStrokes_11(ptr, Identifier))
    fun Clear(): Int = checkHresult(abiIInkCustomStrokes_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e23a88fu, 0xc30eu, 0x420fu, 0x9bdb28902543f0c1uL)
    }
}

interface IInkCustomStrokesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun Add(Name: COpaquePointer?, Strokes: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e23a88fu, 0xc30eu, 0x420fu, 0x9bdb28902543f0c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e23a88fu, 0xc30eu, 0x420fu, 0x9bdb28902543f0c1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).Add(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkCustomStrokesImpl).Clear() } },
            ))
        }
    }
}

private fun abiIInkDisp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDisp_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkDisp_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIInkDisp_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIInkDisp_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDisp_19(self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIInkDisp_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIInkDisp_21(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Float, a2: CPointer<*>?, a3: CPointer<*>?): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Float, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1, address(a2), address(a3)) }

private fun abiIInkDisp_22(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIInkDisp_23(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIInkDisp_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkDisp_25(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInkDisp_26(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkDisp_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIInkDisp_28(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIInkDisp_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIInkDisp_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkDisp_31(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

open class IInkDisp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_7(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun get_ExtendedProperties(Properties: CPointer<*>?): Int = checkHresult(abiIInkDisp_8(ptr, Properties))
    fun get_ExtendedProperties(Properties: CValuesRef<*>?): Int = memScoped { get_ExtendedProperties(Properties?.getPointer(this)) }
    fun get_Dirty(Dirty: CPointer<*>?): Int = checkHresult(abiIInkDisp_9(ptr, Dirty))
    fun get_Dirty(Dirty: CValuesRef<*>?): Int = memScoped { get_Dirty(Dirty?.getPointer(this)) }
    fun put_Dirty(Dirty: Short): Int = checkHresult(abiIInkDisp_10(ptr, Dirty))
    fun get_CustomStrokes(ppunkInkCustomStrokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_11(ptr, ppunkInkCustomStrokes))
    fun get_CustomStrokes(ppunkInkCustomStrokes: CValuesRef<*>?): Int = memScoped { get_CustomStrokes(ppunkInkCustomStrokes?.getPointer(this)) }
    fun GetBoundingBox(BoundingBoxMode: Int, Rectangle: CPointer<*>?): Int = checkHresult(abiIInkDisp_12(ptr, BoundingBoxMode, Rectangle))
    fun GetBoundingBox(BoundingBoxMode: Int, Rectangle: CValuesRef<*>?): Int = memScoped { GetBoundingBox(BoundingBoxMode, Rectangle?.getPointer(this)) }
    fun DeleteStrokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_13(ptr, Strokes))
    fun DeleteStrokes(Strokes: CValuesRef<*>?): Int = memScoped { DeleteStrokes(Strokes?.getPointer(this)) }
    fun DeleteStroke(Stroke: CPointer<*>?): Int = checkHresult(abiIInkDisp_14(ptr, Stroke))
    fun DeleteStroke(Stroke: CValuesRef<*>?): Int = memScoped { DeleteStroke(Stroke?.getPointer(this)) }
    fun ExtractStrokes(Strokes: CPointer<*>?, ExtractFlags: Int, ExtractedInk: CPointer<*>?): Int = checkHresult(abiIInkDisp_15(ptr, Strokes, ExtractFlags, ExtractedInk))
    fun ExtractStrokes(Strokes: CValuesRef<*>?, ExtractFlags: Int, ExtractedInk: CValuesRef<*>?): Int = memScoped { ExtractStrokes(Strokes?.getPointer(this), ExtractFlags, ExtractedInk?.getPointer(this)) }
    fun ExtractWithRectangle(Rectangle: CPointer<*>?, extractFlags: Int, ExtractedInk: CPointer<*>?): Int = checkHresult(abiIInkDisp_16(ptr, Rectangle, extractFlags, ExtractedInk))
    fun ExtractWithRectangle(Rectangle: CValuesRef<*>?, extractFlags: Int, ExtractedInk: CValuesRef<*>?): Int = memScoped { ExtractWithRectangle(Rectangle?.getPointer(this), extractFlags, ExtractedInk?.getPointer(this)) }
    fun Clip(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkDisp_17(ptr, Rectangle))
    fun Clip(Rectangle: CValuesRef<*>?): Int = memScoped { Clip(Rectangle?.getPointer(this)) }
    fun Clone(NewInk: CPointer<*>?): Int = checkHresult(abiIInkDisp_18(ptr, NewInk))
    fun Clone(NewInk: CValuesRef<*>?): Int = memScoped { Clone(NewInk?.getPointer(this)) }
    fun HitTestCircle(X: Int, Y: Int, radius: Float, Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_19(ptr, X, Y, radius, Strokes))
    fun HitTestCircle(X: Int, Y: Int, radius: Float, Strokes: CValuesRef<*>?): Int = memScoped { HitTestCircle(X, Y, radius, Strokes?.getPointer(this)) }
    fun HitTestWithRectangle(SelectionRectangle: CPointer<*>?, IntersectPercent: Float, Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_20(ptr, SelectionRectangle, IntersectPercent, Strokes))
    fun HitTestWithRectangle(SelectionRectangle: CValuesRef<*>?, IntersectPercent: Float, Strokes: CValuesRef<*>?): Int = memScoped { HitTestWithRectangle(SelectionRectangle?.getPointer(this), IntersectPercent, Strokes?.getPointer(this)) }
    fun HitTestWithLasso(Points: CValue<windows.win32.system.variant.VARIANT>, IntersectPercent: Float, LassoPoints: CPointer<*>?, Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_21(ptr, Points, IntersectPercent, LassoPoints, Strokes))
    fun HitTestWithLasso(Points: CValue<windows.win32.system.variant.VARIANT>, IntersectPercent: Float, LassoPoints: CValuesRef<*>?, Strokes: CValuesRef<*>?): Int = memScoped { HitTestWithLasso(Points, IntersectPercent, LassoPoints?.getPointer(this), Strokes?.getPointer(this)) }
    fun NearestPoint(X: Int, Y: Int, PointOnStroke: CPointer<*>?, DistanceFromPacket: CPointer<*>?, Stroke: CPointer<*>?): Int = checkHresult(abiIInkDisp_22(ptr, X, Y, PointOnStroke, DistanceFromPacket, Stroke))
    fun NearestPoint(X: Int, Y: Int, PointOnStroke: CValuesRef<*>?, DistanceFromPacket: CValuesRef<*>?, Stroke: CValuesRef<*>?): Int = memScoped { NearestPoint(X, Y, PointOnStroke?.getPointer(this), DistanceFromPacket?.getPointer(this), Stroke?.getPointer(this)) }
    fun CreateStrokes(StrokeIds: CValue<windows.win32.system.variant.VARIANT>, Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_23(ptr, StrokeIds, Strokes))
    fun CreateStrokes(StrokeIds: CValue<windows.win32.system.variant.VARIANT>, Strokes: CValuesRef<*>?): Int = memScoped { CreateStrokes(StrokeIds, Strokes?.getPointer(this)) }
    fun AddStrokesAtRectangle(SourceStrokes: CPointer<*>?, TargetRectangle: CPointer<*>?): Int = checkHresult(abiIInkDisp_24(ptr, SourceStrokes, TargetRectangle))
    fun AddStrokesAtRectangle(SourceStrokes: CValuesRef<*>?, TargetRectangle: CValuesRef<*>?): Int = memScoped { AddStrokesAtRectangle(SourceStrokes?.getPointer(this), TargetRectangle?.getPointer(this)) }
    fun Save(PersistenceFormat: Int, CompressionMode: Int, Data: CPointer<*>?): Int = checkHresult(abiIInkDisp_25(ptr, PersistenceFormat, CompressionMode, Data))
    fun Save(PersistenceFormat: Int, CompressionMode: Int, Data: CValuesRef<*>?): Int = memScoped { Save(PersistenceFormat, CompressionMode, Data?.getPointer(this)) }
    fun Load(Data: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkDisp_26(ptr, Data))
    fun CreateStroke(PacketData: CValue<windows.win32.system.variant.VARIANT>, PacketDescription: CValue<windows.win32.system.variant.VARIANT>, Stroke: CPointer<*>?): Int = checkHresult(abiIInkDisp_27(ptr, PacketData, PacketDescription, Stroke))
    fun CreateStroke(PacketData: CValue<windows.win32.system.variant.VARIANT>, PacketDescription: CValue<windows.win32.system.variant.VARIANT>, Stroke: CValuesRef<*>?): Int = memScoped { CreateStroke(PacketData, PacketDescription, Stroke?.getPointer(this)) }
    fun ClipboardCopyWithRectangle(Rectangle: CPointer<*>?, ClipboardFormats: Int, ClipboardModes: Int, DataObject: CPointer<*>?): Int = checkHresult(abiIInkDisp_28(ptr, Rectangle, ClipboardFormats, ClipboardModes, DataObject))
    fun ClipboardCopyWithRectangle(Rectangle: CValuesRef<*>?, ClipboardFormats: Int, ClipboardModes: Int, DataObject: CValuesRef<*>?): Int = memScoped { ClipboardCopyWithRectangle(Rectangle?.getPointer(this), ClipboardFormats, ClipboardModes, DataObject?.getPointer(this)) }
    fun ClipboardCopy(strokes: CPointer<*>?, ClipboardFormats: Int, ClipboardModes: Int, DataObject: CPointer<*>?): Int = checkHresult(abiIInkDisp_29(ptr, strokes, ClipboardFormats, ClipboardModes, DataObject))
    fun ClipboardCopy(strokes: CValuesRef<*>?, ClipboardFormats: Int, ClipboardModes: Int, DataObject: CValuesRef<*>?): Int = memScoped { ClipboardCopy(strokes?.getPointer(this), ClipboardFormats, ClipboardModes, DataObject?.getPointer(this)) }
    fun CanPaste(DataObject: CPointer<*>?, CanPaste: CPointer<*>?): Int = checkHresult(abiIInkDisp_30(ptr, DataObject, CanPaste))
    fun CanPaste(DataObject: CValuesRef<*>?, CanPaste: CValuesRef<*>?): Int = memScoped { CanPaste(DataObject?.getPointer(this), CanPaste?.getPointer(this)) }
    fun ClipboardPaste(x: Int, y: Int, DataObject: CPointer<*>?, Strokes: CPointer<*>?): Int = checkHresult(abiIInkDisp_31(ptr, x, y, DataObject, Strokes))
    fun ClipboardPaste(x: Int, y: Int, DataObject: CValuesRef<*>?, Strokes: CValuesRef<*>?): Int = memScoped { ClipboardPaste(x, y, DataObject?.getPointer(this), Strokes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d398fa0u, 0xc4e2u, 0x4fcdu, 0x9973975caaf47ea6uL)
    }
}

interface IInkDispImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun get_ExtendedProperties(Properties: COpaquePointer?): Int
    fun get_Dirty(Dirty: COpaquePointer?): Int
    fun put_Dirty(Dirty: Short): Int
    fun get_CustomStrokes(ppunkInkCustomStrokes: COpaquePointer?): Int
    fun GetBoundingBox(BoundingBoxMode: Int, Rectangle: COpaquePointer?): Int
    fun DeleteStrokes(Strokes: COpaquePointer?): Int
    fun DeleteStroke(Stroke: COpaquePointer?): Int
    fun ExtractStrokes(Strokes: COpaquePointer?, ExtractFlags: Int, ExtractedInk: COpaquePointer?): Int
    fun ExtractWithRectangle(Rectangle: COpaquePointer?, extractFlags: Int, ExtractedInk: COpaquePointer?): Int
    fun Clip(Rectangle: COpaquePointer?): Int
    fun Clone(NewInk: COpaquePointer?): Int
    fun HitTestCircle(X: Int, Y: Int, radius: Float, Strokes: COpaquePointer?): Int
    fun HitTestWithRectangle(SelectionRectangle: COpaquePointer?, IntersectPercent: Float, Strokes: COpaquePointer?): Int
    fun NearestPoint(X: Int, Y: Int, PointOnStroke: COpaquePointer?, DistanceFromPacket: COpaquePointer?, Stroke: COpaquePointer?): Int
    fun AddStrokesAtRectangle(SourceStrokes: COpaquePointer?, TargetRectangle: COpaquePointer?): Int
    fun Save(PersistenceFormat: Int, CompressionMode: Int, Data: COpaquePointer?): Int
    fun ClipboardCopyWithRectangle(Rectangle: COpaquePointer?, ClipboardFormats: Int, ClipboardModes: Int, DataObject: COpaquePointer?): Int
    fun ClipboardCopy(strokes: COpaquePointer?, ClipboardFormats: Int, ClipboardModes: Int, DataObject: COpaquePointer?): Int
    fun CanPaste(DataObject: COpaquePointer?, CanPaste: COpaquePointer?): Int
    fun ClipboardPaste(x: Int, y: Int, DataObject: COpaquePointer?, Strokes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d398fa0u, 0xc4e2u, 0x4fcdu, 0x9973975caaf47ea6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9d398fa0u, 0xc4e2u, 0x4fcdu, 0x9973975caaf47ea6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).get_ExtendedProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).get_Dirty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkDispImpl).put_Dirty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).get_CustomStrokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).GetBoundingBox(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).DeleteStrokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).DeleteStroke(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).ExtractStrokes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).ExtractWithRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).Clip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).HitTestCircle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).HitTestWithRectangle(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).NearestPoint(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).AddStrokesAtRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).Save(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).ClipboardCopyWithRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).ClipboardCopy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).CanPaste(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IInkDispImpl).ClipboardPaste(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInkDivider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivider_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkDivider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkDivider(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkDivider_7(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun putref_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkDivider_8(ptr, Strokes))
    fun putref_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { putref_Strokes(Strokes?.getPointer(this)) }
    fun get_RecognizerContext(RecognizerContext: CPointer<*>?): Int = checkHresult(abiIInkDivider_9(ptr, RecognizerContext))
    fun get_RecognizerContext(RecognizerContext: CValuesRef<*>?): Int = memScoped { get_RecognizerContext(RecognizerContext?.getPointer(this)) }
    fun putref_RecognizerContext(RecognizerContext: CPointer<*>?): Int = checkHresult(abiIInkDivider_10(ptr, RecognizerContext))
    fun putref_RecognizerContext(RecognizerContext: CValuesRef<*>?): Int = memScoped { putref_RecognizerContext(RecognizerContext?.getPointer(this)) }
    fun get_LineHeight(LineHeight: CPointer<*>?): Int = checkHresult(abiIInkDivider_11(ptr, LineHeight))
    fun get_LineHeight(LineHeight: CValuesRef<*>?): Int = memScoped { get_LineHeight(LineHeight?.getPointer(this)) }
    fun put_LineHeight(LineHeight: Int): Int = checkHresult(abiIInkDivider_12(ptr, LineHeight))
    fun Divide(InkDivisionResult: CPointer<*>?): Int = checkHresult(abiIInkDivider_13(ptr, InkDivisionResult))
    fun Divide(InkDivisionResult: CValuesRef<*>?): Int = memScoped { Divide(InkDivisionResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5de00405u, 0xf9a4u, 0x4651u, 0xb0c5c317defd58b9uL)
    }
}

interface IInkDividerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun putref_Strokes(Strokes: COpaquePointer?): Int
    fun get_RecognizerContext(RecognizerContext: COpaquePointer?): Int
    fun putref_RecognizerContext(RecognizerContext: COpaquePointer?): Int
    fun get_LineHeight(LineHeight: COpaquePointer?): Int
    fun put_LineHeight(LineHeight: Int): Int
    fun Divide(InkDivisionResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5de00405u, 0xf9a4u, 0x4651u, 0xb0c5c317defd58b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5de00405u, 0xf9a4u, 0x4651u, 0xb0c5c317defd58b9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).putref_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).get_RecognizerContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).putref_RecognizerContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).get_LineHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkDividerImpl).put_LineHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDividerImpl).Divide(a0) } },
            ))
        }
    }
}

private fun abiIInkDivisionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivisionResult_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInkDivisionResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkDivisionResult_7(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun ResultByType(divisionType: Int, InkDivisionUnits: CPointer<*>?): Int = checkHresult(abiIInkDivisionResult_8(ptr, divisionType, InkDivisionUnits))
    fun ResultByType(divisionType: Int, InkDivisionUnits: CValuesRef<*>?): Int = memScoped { ResultByType(divisionType, InkDivisionUnits?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dbec0a7u, 0x74c7u, 0x4b38u, 0x81ebaa8ef0c24900uL)
    }
}

interface IInkDivisionResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun ResultByType(divisionType: Int, InkDivisionUnits: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dbec0a7u, 0x74c7u, 0x4b38u, 0x81ebaa8ef0c24900uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2dbec0a7u, 0x74c7u, 0x4b38u, 0x81ebaa8ef0c24900uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkDivisionResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkDivisionResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkDivisionResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionResultImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkDivisionResultImpl).ResultByType(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkDivisionUnit_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivisionUnit_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivisionUnit_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivisionUnit_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkDivisionUnit(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnit_7(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun get_DivisionType(divisionType: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnit_8(ptr, divisionType))
    fun get_DivisionType(divisionType: CValuesRef<*>?): Int = memScoped { get_DivisionType(divisionType?.getPointer(this)) }
    fun get_RecognizedString(RecoString: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnit_9(ptr, RecoString))
    fun get_RecognizedString(RecoString: CValuesRef<*>?): Int = memScoped { get_RecognizedString(RecoString?.getPointer(this)) }
    fun get_RotationTransform(RotationTransform: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnit_10(ptr, RotationTransform))
    fun get_RotationTransform(RotationTransform: CValuesRef<*>?): Int = memScoped { get_RotationTransform(RotationTransform?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85aee342u, 0x48b0u, 0x4244u, 0x9dd51ed435410fabuL)
    }
}

interface IInkDivisionUnitImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun get_DivisionType(divisionType: COpaquePointer?): Int
    fun get_RecognizedString(RecoString: COpaquePointer?): Int
    fun get_RotationTransform(RotationTransform: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85aee342u, 0x48b0u, 0x4244u, 0x9dd51ed435410fabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85aee342u, 0x48b0u, 0x4244u, 0x9dd51ed435410fabuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).get_DivisionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).get_RecognizedString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitImpl).get_RotationTransform(a0) } },
            ))
        }
    }
}

private fun abiIInkDivisionUnits_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivisionUnits_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDivisionUnits_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInkDivisionUnits(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnits_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnits_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun Item(Index: Int, InkDivisionUnit: CPointer<*>?): Int = checkHresult(abiIInkDivisionUnits_9(ptr, Index, InkDivisionUnit))
    fun Item(Index: Int, InkDivisionUnit: CValuesRef<*>?): Int = memScoped { Item(Index, InkDivisionUnit?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb5ddc2u, 0x31ccu, 0x4135u, 0xab822c66c9f00c41uL)
    }
}

interface IInkDivisionUnitsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun Item(Index: Int, InkDivisionUnit: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb5ddc2u, 0x31ccu, 0x4135u, 0xab822c66c9f00c41uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bb5ddc2u, 0x31ccu, 0x4135u, 0xab822c66c9f00c41uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkDivisionUnitsImpl).Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkDrawingAttributes_7_71360(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_8_71361(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_9_71362(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_10_71363(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_11_71364(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_12_71365(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_13_71366(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_14_71367(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes_15_71368(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkDrawingAttributes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Color(CurrentColor: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_7_71360(ptr, CurrentColor))
    fun get_Color(CurrentColor: CValuesRef<*>?): Int = memScoped { get_Color(CurrentColor?.getPointer(this)) }
    fun put_Color(NewColor: Int): Int = checkHresult(abiIInkDrawingAttributes_8_71361(ptr, NewColor))
    fun get_Width(CurrentWidth: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_9_71362(ptr, CurrentWidth))
    fun get_Width(CurrentWidth: CValuesRef<*>?): Int = memScoped { get_Width(CurrentWidth?.getPointer(this)) }
    fun put_Width(NewWidth: Float): Int = checkHresult(abiIInkDrawingAttributes_10_71363(ptr, NewWidth))
    fun get_Height(CurrentHeight: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_11_71364(ptr, CurrentHeight))
    fun get_Height(CurrentHeight: CValuesRef<*>?): Int = memScoped { get_Height(CurrentHeight?.getPointer(this)) }
    fun put_Height(NewHeight: Float): Int = checkHresult(abiIInkDrawingAttributes_12_71365(ptr, NewHeight))
    fun get_FitToCurve(Flag: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_13_71366(ptr, Flag))
    fun get_FitToCurve(Flag: CValuesRef<*>?): Int = memScoped { get_FitToCurve(Flag?.getPointer(this)) }
    fun put_FitToCurve(Flag: Short): Int = checkHresult(abiIInkDrawingAttributes_14_71367(ptr, Flag))
    fun get_IgnorePressure(Flag: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_15_71368(ptr, Flag))
    fun get_IgnorePressure(Flag: CValuesRef<*>?): Int = memScoped { get_IgnorePressure(Flag?.getPointer(this)) }
    fun put_IgnorePressure(Flag: Short): Int = checkHresult(abiIInkDrawingAttributes_16(ptr, Flag))
    fun get_AntiAliased(Flag: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_17(ptr, Flag))
    fun get_AntiAliased(Flag: CValuesRef<*>?): Int = memScoped { get_AntiAliased(Flag?.getPointer(this)) }
    fun put_AntiAliased(Flag: Short): Int = checkHresult(abiIInkDrawingAttributes_18(ptr, Flag))
    fun get_Transparency(CurrentTransparency: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_19(ptr, CurrentTransparency))
    fun get_Transparency(CurrentTransparency: CValuesRef<*>?): Int = memScoped { get_Transparency(CurrentTransparency?.getPointer(this)) }
    fun put_Transparency(NewTransparency: Int): Int = checkHresult(abiIInkDrawingAttributes_20(ptr, NewTransparency))
    fun get_RasterOperation(CurrentRasterOperation: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_21(ptr, CurrentRasterOperation))
    fun get_RasterOperation(CurrentRasterOperation: CValuesRef<*>?): Int = memScoped { get_RasterOperation(CurrentRasterOperation?.getPointer(this)) }
    fun put_RasterOperation(NewRasterOperation: Int): Int = checkHresult(abiIInkDrawingAttributes_22(ptr, NewRasterOperation))
    fun get_PenTip(CurrentPenTip: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_23(ptr, CurrentPenTip))
    fun get_PenTip(CurrentPenTip: CValuesRef<*>?): Int = memScoped { get_PenTip(CurrentPenTip?.getPointer(this)) }
    fun put_PenTip(NewPenTip: Int): Int = checkHresult(abiIInkDrawingAttributes_24(ptr, NewPenTip))
    fun get_ExtendedProperties(Properties: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_25(ptr, Properties))
    fun get_ExtendedProperties(Properties: CValuesRef<*>?): Int = memScoped { get_ExtendedProperties(Properties?.getPointer(this)) }
    fun Clone(DrawingAttributes: CPointer<*>?): Int = checkHresult(abiIInkDrawingAttributes_26(ptr, DrawingAttributes))
    fun Clone(DrawingAttributes: CValuesRef<*>?): Int = memScoped { Clone(DrawingAttributes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf519b75u, 0xa15u, 0x4623u, 0xadc9c00d436a8092uL)
    }
}

interface IInkDrawingAttributesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Color(CurrentColor: COpaquePointer?): Int
    fun put_Color(NewColor: Int): Int
    fun get_Width(CurrentWidth: COpaquePointer?): Int
    fun put_Width(NewWidth: Float): Int
    fun get_Height(CurrentHeight: COpaquePointer?): Int
    fun put_Height(NewHeight: Float): Int
    fun get_FitToCurve(Flag: COpaquePointer?): Int
    fun put_FitToCurve(Flag: Short): Int
    fun get_IgnorePressure(Flag: COpaquePointer?): Int
    fun put_IgnorePressure(Flag: Short): Int
    fun get_AntiAliased(Flag: COpaquePointer?): Int
    fun put_AntiAliased(Flag: Short): Int
    fun get_Transparency(CurrentTransparency: COpaquePointer?): Int
    fun put_Transparency(NewTransparency: Int): Int
    fun get_RasterOperation(CurrentRasterOperation: COpaquePointer?): Int
    fun put_RasterOperation(NewRasterOperation: Int): Int
    fun get_PenTip(CurrentPenTip: COpaquePointer?): Int
    fun put_PenTip(NewPenTip: Int): Int
    fun get_ExtendedProperties(Properties: COpaquePointer?): Int
    fun Clone(DrawingAttributes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf519b75u, 0xa15u, 0x4623u, 0xadc9c00d436a8092uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf519b75u, 0xa15u, 0x4623u, 0xadc9c00d436a8092uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkDrawingAttributesImpl).put_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkDrawingAttributesImpl).put_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkDrawingAttributesImpl).put_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_FitToCurve(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkDrawingAttributesImpl).put_FitToCurve(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_IgnorePressure(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkDrawingAttributesImpl).put_IgnorePressure(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_AntiAliased(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkDrawingAttributesImpl).put_AntiAliased(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_Transparency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkDrawingAttributesImpl).put_Transparency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_RasterOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkDrawingAttributesImpl).put_RasterOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_PenTip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkDrawingAttributesImpl).put_PenTip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).get_ExtendedProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkDrawingAttributesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIInkEdit_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkEdit_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_23(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkEdit_27(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkEdit_28(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIInkEdit_29(self: COpaquePointer?, a0: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkEdit_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_44(self: COpaquePointer?, a0: Int): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_46(self: COpaquePointer?, a0: Short): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkEdit_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_48(self: COpaquePointer?, a0: Short): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkEdit_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_50(self: COpaquePointer?, a0: Int): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_52(self: COpaquePointer?, a0: Short): Int = method(self, 52).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkEdit_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_54(self: COpaquePointer?, a0: Int): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_56(self: COpaquePointer?, a0: Short): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkEdit_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_58(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_60(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_62(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_64(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_66(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_68(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_70(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_72(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkEdit_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_76(self: COpaquePointer?, a0: Int): Int = method(self, 76).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_78(self: COpaquePointer?, a0: Int): Int = method(self, 78).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkEdit_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkEdit_83(self: COpaquePointer?): Int = method(self, 83).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkEdit(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIInkEdit_7(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_UseMouseForInput(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_8(ptr, pVal))
    fun get_UseMouseForInput(pVal: CValuesRef<*>?): Int = memScoped { get_UseMouseForInput(pVal?.getPointer(this)) }
    fun put_UseMouseForInput(newVal: Short): Int = checkHresult(abiIInkEdit_9(ptr, newVal))
    fun get_InkMode(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_10(ptr, pVal))
    fun get_InkMode(pVal: CValuesRef<*>?): Int = memScoped { get_InkMode(pVal?.getPointer(this)) }
    fun put_InkMode(newVal: Int): Int = checkHresult(abiIInkEdit_11(ptr, newVal))
    fun get_InkInsertMode(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_12(ptr, pVal))
    fun get_InkInsertMode(pVal: CValuesRef<*>?): Int = memScoped { get_InkInsertMode(pVal?.getPointer(this)) }
    fun put_InkInsertMode(newVal: Int): Int = checkHresult(abiIInkEdit_13(ptr, newVal))
    fun get_DrawingAttributes(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_14(ptr, pVal))
    fun get_DrawingAttributes(pVal: CValuesRef<*>?): Int = memScoped { get_DrawingAttributes(pVal?.getPointer(this)) }
    fun putref_DrawingAttributes(newVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_15(ptr, newVal))
    fun putref_DrawingAttributes(newVal: CValuesRef<*>?): Int = memScoped { putref_DrawingAttributes(newVal?.getPointer(this)) }
    fun get_RecognitionTimeout(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_16(ptr, pVal))
    fun get_RecognitionTimeout(pVal: CValuesRef<*>?): Int = memScoped { get_RecognitionTimeout(pVal?.getPointer(this)) }
    fun put_RecognitionTimeout(newVal: Int): Int = checkHresult(abiIInkEdit_17(ptr, newVal))
    fun get_Recognizer(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_18(ptr, pVal))
    fun get_Recognizer(pVal: CValuesRef<*>?): Int = memScoped { get_Recognizer(pVal?.getPointer(this)) }
    fun putref_Recognizer(newVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_19(ptr, newVal))
    fun putref_Recognizer(newVal: CValuesRef<*>?): Int = memScoped { putref_Recognizer(newVal?.getPointer(this)) }
    fun get_Factoid(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_20(ptr, pVal))
    fun get_Factoid(pVal: CValuesRef<*>?): Int = memScoped { get_Factoid(pVal?.getPointer(this)) }
    fun put_Factoid(newVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_21(ptr, newVal))
    fun put_Factoid(newVal: CValuesRef<*>?): Int = memScoped { put_Factoid(newVal?.getPointer(this)) }
    fun get_SelInks(pSelInk: CPointer<*>?): Int = checkHresult(abiIInkEdit_22(ptr, pSelInk))
    fun get_SelInks(pSelInk: CValuesRef<*>?): Int = memScoped { get_SelInks(pSelInk?.getPointer(this)) }
    fun put_SelInks(SelInk: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_23(ptr, SelInk))
    fun get_SelInksDisplayMode(pInkDisplayMode: CPointer<*>?): Int = checkHresult(abiIInkEdit_24(ptr, pInkDisplayMode))
    fun get_SelInksDisplayMode(pInkDisplayMode: CValuesRef<*>?): Int = memScoped { get_SelInksDisplayMode(pInkDisplayMode?.getPointer(this)) }
    fun put_SelInksDisplayMode(InkDisplayMode: Int): Int = checkHresult(abiIInkEdit_25(ptr, InkDisplayMode))
    fun Recognize(): Int = checkHresult(abiIInkEdit_26(ptr))
    fun GetGestureStatus(Gesture: Int, pListen: CPointer<*>?): Int = checkHresult(abiIInkEdit_27(ptr, Gesture, pListen))
    fun GetGestureStatus(Gesture: Int, pListen: CValuesRef<*>?): Int = memScoped { GetGestureStatus(Gesture, pListen?.getPointer(this)) }
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int = checkHresult(abiIInkEdit_28(ptr, Gesture, Listen))
    fun put_BackColor(clr: UInt): Int = checkHresult(abiIInkEdit_29(ptr, clr))
    fun get_BackColor(pclr: CPointer<*>?): Int = checkHresult(abiIInkEdit_30(ptr, pclr))
    fun get_BackColor(pclr: CValuesRef<*>?): Int = memScoped { get_BackColor(pclr?.getPointer(this)) }
    fun get_Appearance(pAppearance: CPointer<*>?): Int = checkHresult(abiIInkEdit_31(ptr, pAppearance))
    fun get_Appearance(pAppearance: CValuesRef<*>?): Int = memScoped { get_Appearance(pAppearance?.getPointer(this)) }
    fun put_Appearance(pAppearance: Int): Int = checkHresult(abiIInkEdit_32(ptr, pAppearance))
    fun get_BorderStyle(pBorderStyle: CPointer<*>?): Int = checkHresult(abiIInkEdit_33(ptr, pBorderStyle))
    fun get_BorderStyle(pBorderStyle: CValuesRef<*>?): Int = memScoped { get_BorderStyle(pBorderStyle?.getPointer(this)) }
    fun put_BorderStyle(pBorderStyle: Int): Int = checkHresult(abiIInkEdit_34(ptr, pBorderStyle))
    fun get_Hwnd(pohHwnd: CPointer<*>?): Int = checkHresult(abiIInkEdit_35(ptr, pohHwnd))
    fun get_Hwnd(pohHwnd: CValuesRef<*>?): Int = memScoped { get_Hwnd(pohHwnd?.getPointer(this)) }
    fun get_Font(ppFont: CPointer<*>?): Int = checkHresult(abiIInkEdit_36(ptr, ppFont))
    fun get_Font(ppFont: CValuesRef<*>?): Int = memScoped { get_Font(ppFont?.getPointer(this)) }
    fun putref_Font(ppFont: CPointer<*>?): Int = checkHresult(abiIInkEdit_37(ptr, ppFont))
    fun putref_Font(ppFont: CValuesRef<*>?): Int = memScoped { putref_Font(ppFont?.getPointer(this)) }
    fun get_Text(pbstrText: CPointer<*>?): Int = checkHresult(abiIInkEdit_38(ptr, pbstrText))
    fun get_Text(pbstrText: CValuesRef<*>?): Int = memScoped { get_Text(pbstrText?.getPointer(this)) }
    fun put_Text(pbstrText: CPointer<*>?): Int = checkHresult(abiIInkEdit_39(ptr, pbstrText))
    fun put_Text(pbstrText: CValuesRef<*>?): Int = memScoped { put_Text(pbstrText?.getPointer(this)) }
    fun get_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkEdit_40(ptr, MouseIcon))
    fun get_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { get_MouseIcon(MouseIcon?.getPointer(this)) }
    fun put_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkEdit_41(ptr, MouseIcon))
    fun put_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { put_MouseIcon(MouseIcon?.getPointer(this)) }
    fun putref_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkEdit_42(ptr, MouseIcon))
    fun putref_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { putref_MouseIcon(MouseIcon?.getPointer(this)) }
    fun get_MousePointer(MousePointer: CPointer<*>?): Int = checkHresult(abiIInkEdit_43(ptr, MousePointer))
    fun get_MousePointer(MousePointer: CValuesRef<*>?): Int = memScoped { get_MousePointer(MousePointer?.getPointer(this)) }
    fun put_MousePointer(MousePointer: Int): Int = checkHresult(abiIInkEdit_44(ptr, MousePointer))
    fun get_Locked(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_45(ptr, pVal))
    fun get_Locked(pVal: CValuesRef<*>?): Int = memScoped { get_Locked(pVal?.getPointer(this)) }
    fun put_Locked(newVal: Short): Int = checkHresult(abiIInkEdit_46(ptr, newVal))
    fun get_Enabled(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_47(ptr, pVal))
    fun get_Enabled(pVal: CValuesRef<*>?): Int = memScoped { get_Enabled(pVal?.getPointer(this)) }
    fun put_Enabled(newVal: Short): Int = checkHresult(abiIInkEdit_48(ptr, newVal))
    fun get_MaxLength(plMaxLength: CPointer<*>?): Int = checkHresult(abiIInkEdit_49(ptr, plMaxLength))
    fun get_MaxLength(plMaxLength: CValuesRef<*>?): Int = memScoped { get_MaxLength(plMaxLength?.getPointer(this)) }
    fun put_MaxLength(lMaxLength: Int): Int = checkHresult(abiIInkEdit_50(ptr, lMaxLength))
    fun get_MultiLine(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_51(ptr, pVal))
    fun get_MultiLine(pVal: CValuesRef<*>?): Int = memScoped { get_MultiLine(pVal?.getPointer(this)) }
    fun put_MultiLine(newVal: Short): Int = checkHresult(abiIInkEdit_52(ptr, newVal))
    fun get_ScrollBars(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_53(ptr, pVal))
    fun get_ScrollBars(pVal: CValuesRef<*>?): Int = memScoped { get_ScrollBars(pVal?.getPointer(this)) }
    fun put_ScrollBars(newVal: Int): Int = checkHresult(abiIInkEdit_54(ptr, newVal))
    fun get_DisableNoScroll(pVal: CPointer<*>?): Int = checkHresult(abiIInkEdit_55(ptr, pVal))
    fun get_DisableNoScroll(pVal: CValuesRef<*>?): Int = memScoped { get_DisableNoScroll(pVal?.getPointer(this)) }
    fun put_DisableNoScroll(newVal: Short): Int = checkHresult(abiIInkEdit_56(ptr, newVal))
    fun get_SelAlignment(pvarSelAlignment: CPointer<*>?): Int = checkHresult(abiIInkEdit_57(ptr, pvarSelAlignment))
    fun get_SelAlignment(pvarSelAlignment: CValuesRef<*>?): Int = memScoped { get_SelAlignment(pvarSelAlignment?.getPointer(this)) }
    fun put_SelAlignment(pvarSelAlignment: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_58(ptr, pvarSelAlignment))
    fun get_SelBold(pvarSelBold: CPointer<*>?): Int = checkHresult(abiIInkEdit_59(ptr, pvarSelBold))
    fun get_SelBold(pvarSelBold: CValuesRef<*>?): Int = memScoped { get_SelBold(pvarSelBold?.getPointer(this)) }
    fun put_SelBold(pvarSelBold: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_60(ptr, pvarSelBold))
    fun get_SelItalic(pvarSelItalic: CPointer<*>?): Int = checkHresult(abiIInkEdit_61(ptr, pvarSelItalic))
    fun get_SelItalic(pvarSelItalic: CValuesRef<*>?): Int = memScoped { get_SelItalic(pvarSelItalic?.getPointer(this)) }
    fun put_SelItalic(pvarSelItalic: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_62(ptr, pvarSelItalic))
    fun get_SelUnderline(pvarSelUnderline: CPointer<*>?): Int = checkHresult(abiIInkEdit_63(ptr, pvarSelUnderline))
    fun get_SelUnderline(pvarSelUnderline: CValuesRef<*>?): Int = memScoped { get_SelUnderline(pvarSelUnderline?.getPointer(this)) }
    fun put_SelUnderline(pvarSelUnderline: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_64(ptr, pvarSelUnderline))
    fun get_SelColor(pvarSelColor: CPointer<*>?): Int = checkHresult(abiIInkEdit_65(ptr, pvarSelColor))
    fun get_SelColor(pvarSelColor: CValuesRef<*>?): Int = memScoped { get_SelColor(pvarSelColor?.getPointer(this)) }
    fun put_SelColor(pvarSelColor: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_66(ptr, pvarSelColor))
    fun get_SelFontName(pvarSelFontName: CPointer<*>?): Int = checkHresult(abiIInkEdit_67(ptr, pvarSelFontName))
    fun get_SelFontName(pvarSelFontName: CValuesRef<*>?): Int = memScoped { get_SelFontName(pvarSelFontName?.getPointer(this)) }
    fun put_SelFontName(pvarSelFontName: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_68(ptr, pvarSelFontName))
    fun get_SelFontSize(pvarSelFontSize: CPointer<*>?): Int = checkHresult(abiIInkEdit_69(ptr, pvarSelFontSize))
    fun get_SelFontSize(pvarSelFontSize: CValuesRef<*>?): Int = memScoped { get_SelFontSize(pvarSelFontSize?.getPointer(this)) }
    fun put_SelFontSize(pvarSelFontSize: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_70(ptr, pvarSelFontSize))
    fun get_SelCharOffset(pvarSelCharOffset: CPointer<*>?): Int = checkHresult(abiIInkEdit_71(ptr, pvarSelCharOffset))
    fun get_SelCharOffset(pvarSelCharOffset: CValuesRef<*>?): Int = memScoped { get_SelCharOffset(pvarSelCharOffset?.getPointer(this)) }
    fun put_SelCharOffset(pvarSelCharOffset: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkEdit_72(ptr, pvarSelCharOffset))
    fun get_TextRTF(pbstrTextRTF: CPointer<*>?): Int = checkHresult(abiIInkEdit_73(ptr, pbstrTextRTF))
    fun get_TextRTF(pbstrTextRTF: CValuesRef<*>?): Int = memScoped { get_TextRTF(pbstrTextRTF?.getPointer(this)) }
    fun put_TextRTF(pbstrTextRTF: CPointer<*>?): Int = checkHresult(abiIInkEdit_74(ptr, pbstrTextRTF))
    fun put_TextRTF(pbstrTextRTF: CValuesRef<*>?): Int = memScoped { put_TextRTF(pbstrTextRTF?.getPointer(this)) }
    fun get_SelStart(plSelStart: CPointer<*>?): Int = checkHresult(abiIInkEdit_75(ptr, plSelStart))
    fun get_SelStart(plSelStart: CValuesRef<*>?): Int = memScoped { get_SelStart(plSelStart?.getPointer(this)) }
    fun put_SelStart(plSelStart: Int): Int = checkHresult(abiIInkEdit_76(ptr, plSelStart))
    fun get_SelLength(plSelLength: CPointer<*>?): Int = checkHresult(abiIInkEdit_77(ptr, plSelLength))
    fun get_SelLength(plSelLength: CValuesRef<*>?): Int = memScoped { get_SelLength(plSelLength?.getPointer(this)) }
    fun put_SelLength(plSelLength: Int): Int = checkHresult(abiIInkEdit_78(ptr, plSelLength))
    fun get_SelText(pbstrSelText: CPointer<*>?): Int = checkHresult(abiIInkEdit_79(ptr, pbstrSelText))
    fun get_SelText(pbstrSelText: CValuesRef<*>?): Int = memScoped { get_SelText(pbstrSelText?.getPointer(this)) }
    fun put_SelText(pbstrSelText: CPointer<*>?): Int = checkHresult(abiIInkEdit_80(ptr, pbstrSelText))
    fun put_SelText(pbstrSelText: CValuesRef<*>?): Int = memScoped { put_SelText(pbstrSelText?.getPointer(this)) }
    fun get_SelRTF(pbstrSelRTF: CPointer<*>?): Int = checkHresult(abiIInkEdit_81(ptr, pbstrSelRTF))
    fun get_SelRTF(pbstrSelRTF: CValuesRef<*>?): Int = memScoped { get_SelRTF(pbstrSelRTF?.getPointer(this)) }
    fun put_SelRTF(pbstrSelRTF: CPointer<*>?): Int = checkHresult(abiIInkEdit_82(ptr, pbstrSelRTF))
    fun put_SelRTF(pbstrSelRTF: CValuesRef<*>?): Int = memScoped { put_SelRTF(pbstrSelRTF?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIInkEdit_83(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2127a19u, 0xfbfbu, 0x4aedu, 0x84643f36d78cfefbuL)
    }
}

interface IInkEditImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_UseMouseForInput(pVal: COpaquePointer?): Int
    fun put_UseMouseForInput(newVal: Short): Int
    fun get_InkMode(pVal: COpaquePointer?): Int
    fun put_InkMode(newVal: Int): Int
    fun get_InkInsertMode(pVal: COpaquePointer?): Int
    fun put_InkInsertMode(newVal: Int): Int
    fun get_DrawingAttributes(pVal: COpaquePointer?): Int
    fun putref_DrawingAttributes(newVal: COpaquePointer?): Int
    fun get_RecognitionTimeout(pVal: COpaquePointer?): Int
    fun put_RecognitionTimeout(newVal: Int): Int
    fun get_Recognizer(pVal: COpaquePointer?): Int
    fun putref_Recognizer(newVal: COpaquePointer?): Int
    fun get_Factoid(pVal: COpaquePointer?): Int
    fun put_Factoid(newVal: COpaquePointer?): Int
    fun get_SelInks(pSelInk: COpaquePointer?): Int
    fun get_SelInksDisplayMode(pInkDisplayMode: COpaquePointer?): Int
    fun put_SelInksDisplayMode(InkDisplayMode: Int): Int
    fun Recognize(): Int
    fun GetGestureStatus(Gesture: Int, pListen: COpaquePointer?): Int
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int
    fun put_BackColor(clr: UInt): Int
    fun get_BackColor(pclr: COpaquePointer?): Int
    fun get_Appearance(pAppearance: COpaquePointer?): Int
    fun put_Appearance(pAppearance: Int): Int
    fun get_BorderStyle(pBorderStyle: COpaquePointer?): Int
    fun put_BorderStyle(pBorderStyle: Int): Int
    fun get_Hwnd(pohHwnd: COpaquePointer?): Int
    fun get_Font(ppFont: COpaquePointer?): Int
    fun putref_Font(ppFont: COpaquePointer?): Int
    fun get_Text(pbstrText: COpaquePointer?): Int
    fun put_Text(pbstrText: COpaquePointer?): Int
    fun get_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun put_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun putref_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun get_MousePointer(MousePointer: COpaquePointer?): Int
    fun put_MousePointer(MousePointer: Int): Int
    fun get_Locked(pVal: COpaquePointer?): Int
    fun put_Locked(newVal: Short): Int
    fun get_Enabled(pVal: COpaquePointer?): Int
    fun put_Enabled(newVal: Short): Int
    fun get_MaxLength(plMaxLength: COpaquePointer?): Int
    fun put_MaxLength(lMaxLength: Int): Int
    fun get_MultiLine(pVal: COpaquePointer?): Int
    fun put_MultiLine(newVal: Short): Int
    fun get_ScrollBars(pVal: COpaquePointer?): Int
    fun put_ScrollBars(newVal: Int): Int
    fun get_DisableNoScroll(pVal: COpaquePointer?): Int
    fun put_DisableNoScroll(newVal: Short): Int
    fun get_SelAlignment(pvarSelAlignment: COpaquePointer?): Int
    fun get_SelBold(pvarSelBold: COpaquePointer?): Int
    fun get_SelItalic(pvarSelItalic: COpaquePointer?): Int
    fun get_SelUnderline(pvarSelUnderline: COpaquePointer?): Int
    fun get_SelColor(pvarSelColor: COpaquePointer?): Int
    fun get_SelFontName(pvarSelFontName: COpaquePointer?): Int
    fun get_SelFontSize(pvarSelFontSize: COpaquePointer?): Int
    fun get_SelCharOffset(pvarSelCharOffset: COpaquePointer?): Int
    fun get_TextRTF(pbstrTextRTF: COpaquePointer?): Int
    fun put_TextRTF(pbstrTextRTF: COpaquePointer?): Int
    fun get_SelStart(plSelStart: COpaquePointer?): Int
    fun put_SelStart(plSelStart: Int): Int
    fun get_SelLength(plSelLength: COpaquePointer?): Int
    fun put_SelLength(plSelLength: Int): Int
    fun get_SelText(pbstrSelText: COpaquePointer?): Int
    fun put_SelText(pbstrSelText: COpaquePointer?): Int
    fun get_SelRTF(pbstrSelRTF: COpaquePointer?): Int
    fun put_SelRTF(pbstrSelRTF: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2127a19u, 0xfbfbu, 0x4aedu, 0x84643f36d78cfefbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2127a19u, 0xfbfbu, 0x4aedu, 0x84643f36d78cfefbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_UseMouseForInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkEditImpl).put_UseMouseForInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_InkMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_InkMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_InkInsertMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_InkInsertMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).putref_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_RecognitionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_RecognitionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Recognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).putref_Recognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Factoid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).put_Factoid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelInks(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelInksDisplayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_SelInksDisplayMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).Recognize() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).GetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkEditImpl).SetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInkEditImpl).put_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Hwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).putref_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).put_Text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).put_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).putref_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Locked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkEditImpl).put_Locked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkEditImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_MaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_MaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_MultiLine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkEditImpl).put_MultiLine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_ScrollBars(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_ScrollBars(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_DisableNoScroll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkEditImpl).put_DisableNoScroll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelAlignment(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelBold(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelItalic(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelUnderline(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelColor(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelFontName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelFontSize(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelCharOffset(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_TextRTF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).put_TextRTF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_SelStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkEditImpl).put_SelLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).put_SelText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).get_SelRTF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).put_SelRTF(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkEditImpl).Refresh() } },
            ))
        }
    }
}

private fun abiIInkExtendedProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkExtendedProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkExtendedProperties_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIInkExtendedProperties_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIInkExtendedProperties_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkExtendedProperties_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkExtendedProperties_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInkExtendedProperties(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperties_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperties_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun Item(Identifier: CValue<windows.win32.system.variant.VARIANT>, Item: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperties_9(ptr, Identifier, Item))
    fun Item(Identifier: CValue<windows.win32.system.variant.VARIANT>, Item: CValuesRef<*>?): Int = memScoped { Item(Identifier, Item?.getPointer(this)) }
    fun Add(Guid: CPointer<*>?, Data: CValue<windows.win32.system.variant.VARIANT>, InkExtendedProperty: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperties_10(ptr, Guid, Data, InkExtendedProperty))
    fun Add(Guid: CValuesRef<*>?, Data: CValue<windows.win32.system.variant.VARIANT>, InkExtendedProperty: CValuesRef<*>?): Int = memScoped { Add(Guid?.getPointer(this), Data, InkExtendedProperty?.getPointer(this)) }
    fun Remove(Identifier: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkExtendedProperties_11(ptr, Identifier))
    fun Clear(): Int = checkHresult(abiIInkExtendedProperties_12(ptr))
    fun DoesPropertyExist(Guid: CPointer<*>?, DoesPropertyExist: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperties_13(ptr, Guid, DoesPropertyExist))
    fun DoesPropertyExist(Guid: CValuesRef<*>?, DoesPropertyExist: CValuesRef<*>?): Int = memScoped { DoesPropertyExist(Guid?.getPointer(this), DoesPropertyExist?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89f2a8beu, 0x95a9u, 0x4530u, 0x8b8f88e971e3e25fuL)
    }
}

interface IInkExtendedPropertiesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun Clear(): Int
    fun DoesPropertyExist(Guid: COpaquePointer?, DoesPropertyExist: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89f2a8beu, 0x95a9u, 0x4530u, 0x8b8f88e971e3e25fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89f2a8beu, 0x95a9u, 0x4530u, 0x8b8f88e971e3e25fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).get__NewEnum(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertiesImpl).DoesPropertyExist(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkExtendedProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkExtendedProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkExtendedProperty_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IInkExtendedProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Guid(Guid: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperty_7(ptr, Guid))
    fun get_Guid(Guid: CValuesRef<*>?): Int = memScoped { get_Guid(Guid?.getPointer(this)) }
    fun get_Data(Data: CPointer<*>?): Int = checkHresult(abiIInkExtendedProperty_8(ptr, Data))
    fun get_Data(Data: CValuesRef<*>?): Int = memScoped { get_Data(Data?.getPointer(this)) }
    fun put_Data(Data: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkExtendedProperty_9(ptr, Data))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb489209u, 0xb7c3u, 0x411du, 0x90f61548cfff271euL)
    }
}

interface IInkExtendedPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Guid(Guid: COpaquePointer?): Int
    fun get_Data(Data: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb489209u, 0xb7c3u, 0x411du, 0x90f61548cfff271euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb489209u, 0xb7c3u, 0x411du, 0x90f61548cfff271euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertyImpl).get_Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkExtendedPropertyImpl).get_Data(a0) } },
                null,
            ))
        }
    }
}

private fun abiIInkGesture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkGesture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkGesture_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInkGesture(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Confidence(Confidence: CPointer<*>?): Int = checkHresult(abiIInkGesture_7(ptr, Confidence))
    fun get_Confidence(Confidence: CValuesRef<*>?): Int = memScoped { get_Confidence(Confidence?.getPointer(this)) }
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiIInkGesture_8(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun GetHotPoint(X: CPointer<*>?, Y: CPointer<*>?): Int = checkHresult(abiIInkGesture_9(ptr, X, Y))
    fun GetHotPoint(X: CValuesRef<*>?, Y: CValuesRef<*>?): Int = memScoped { GetHotPoint(X?.getPointer(this), Y?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bdc0a97u, 0x4e5u, 0x4e26u, 0xb81318f052d41defuL)
    }
}

interface IInkGestureImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Confidence(Confidence: COpaquePointer?): Int
    fun get_Id(Id: COpaquePointer?): Int
    fun GetHotPoint(X: COpaquePointer?, Y: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bdc0a97u, 0x4e5u, 0x4e26u, 0xb81318f052d41defuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bdc0a97u, 0x4e5u, 0x4e26u, 0xb81318f052d41defuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).get_Confidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkGestureImpl).GetHotPoint(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkLineInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkLineInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkLineInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkLineInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

private fun abiIInkLineInfo_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIInkLineInfo_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkLineInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFormat(pim: CPointer<*>?): Int = checkHresult(abiIInkLineInfo_3(ptr, pim))
    fun SetFormat(pim: CValuesRef<*>?): Int = memScoped { SetFormat(pim?.getPointer(this)) }
    fun GetFormat(pim: CPointer<*>?): Int = checkHresult(abiIInkLineInfo_4(ptr, pim))
    fun GetFormat(pim: CValuesRef<*>?): Int = memScoped { GetFormat(pim?.getPointer(this)) }
    fun GetInkExtent(pim: CPointer<*>?, pnWidth: CPointer<*>?): Int = checkHresult(abiIInkLineInfo_5(ptr, pim, pnWidth))
    fun GetInkExtent(pim: CValuesRef<*>?, pnWidth: CValuesRef<*>?): Int = memScoped { GetInkExtent(pim?.getPointer(this), pnWidth?.getPointer(this)) }
    fun GetCandidate(nCandidateNum: UInt, pwcRecogWord: CPointer<*>?, pcwcRecogWord: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIInkLineInfo_6(ptr, nCandidateNum, pwcRecogWord, pcwcRecogWord, dwFlags))
    fun GetCandidate(nCandidateNum: UInt, pwcRecogWord: CValuesRef<*>?, pcwcRecogWord: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetCandidate(nCandidateNum, pwcRecogWord?.getPointer(this), pcwcRecogWord?.getPointer(this), dwFlags) }
    fun SetCandidate(nCandidateNum: UInt, strRecogWord: CPointer<*>?): Int = checkHresult(abiIInkLineInfo_7(ptr, nCandidateNum, strRecogWord))
    fun SetCandidate(nCandidateNum: UInt, strRecogWord: CValuesRef<*>?): Int = memScoped { SetCandidate(nCandidateNum, strRecogWord?.getPointer(this)) }
    fun Recognize(): Int = checkHresult(abiIInkLineInfo_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c1c5ad6u, 0xf22fu, 0x4de4u, 0xb453a2cc482e7c33uL)
    }
}

interface IInkLineInfoImpl {
    fun SetFormat(pim: COpaquePointer?): Int
    fun GetFormat(pim: COpaquePointer?): Int
    fun GetInkExtent(pim: COpaquePointer?, pnWidth: COpaquePointer?): Int
    fun GetCandidate(nCandidateNum: UInt, pwcRecogWord: COpaquePointer?, pcwcRecogWord: COpaquePointer?, dwFlags: UInt): Int
    fun SetCandidate(nCandidateNum: UInt, strRecogWord: COpaquePointer?): Int
    fun Recognize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c1c5ad6u, 0xf22fu, 0x4de4u, 0xb453a2cc482e7c33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c1c5ad6u, 0xf22fu, 0x4de4u, 0xb453a2cc482e7c33uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkLineInfoImpl).SetFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkLineInfoImpl).GetFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkLineInfoImpl).GetInkExtent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IInkLineInfoImpl).GetCandidate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInkLineInfoImpl).SetCandidate(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkLineInfoImpl).Recognize() } },
            ))
        }
    }
}

private fun abiIInkOverlay_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkOverlay_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkOverlay_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkOverlay_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_25(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkOverlay_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_36(self: COpaquePointer?, a0: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_40(self: COpaquePointer?, a0: Int): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkOverlay_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_48(self: COpaquePointer?, a0: Short): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkOverlay_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_50(self: COpaquePointer?, a0: Short): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkOverlay_51(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInkOverlay_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_53(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIInkOverlay_54(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkOverlay_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_57(self: COpaquePointer?, a0: Short): Int = method(self, 57).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkOverlay_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkOverlay_59(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkOverlay_60(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 60).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IInkOverlay(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_hWnd(CurrentWindow: CPointer<*>?): Int = checkHresult(abiIInkOverlay_7(ptr, CurrentWindow))
    fun get_hWnd(CurrentWindow: CValuesRef<*>?): Int = memScoped { get_hWnd(CurrentWindow?.getPointer(this)) }
    fun put_hWnd(NewWindow: Long): Int = checkHresult(abiIInkOverlay_8(ptr, NewWindow))
    fun get_Enabled(Collecting: CPointer<*>?): Int = checkHresult(abiIInkOverlay_9(ptr, Collecting))
    fun get_Enabled(Collecting: CValuesRef<*>?): Int = memScoped { get_Enabled(Collecting?.getPointer(this)) }
    fun put_Enabled(Collecting: Short): Int = checkHresult(abiIInkOverlay_10(ptr, Collecting))
    fun get_DefaultDrawingAttributes(CurrentAttributes: CPointer<*>?): Int = checkHresult(abiIInkOverlay_11(ptr, CurrentAttributes))
    fun get_DefaultDrawingAttributes(CurrentAttributes: CValuesRef<*>?): Int = memScoped { get_DefaultDrawingAttributes(CurrentAttributes?.getPointer(this)) }
    fun putref_DefaultDrawingAttributes(NewAttributes: CPointer<*>?): Int = checkHresult(abiIInkOverlay_12(ptr, NewAttributes))
    fun putref_DefaultDrawingAttributes(NewAttributes: CValuesRef<*>?): Int = memScoped { putref_DefaultDrawingAttributes(NewAttributes?.getPointer(this)) }
    fun get_Renderer(CurrentInkRenderer: CPointer<*>?): Int = checkHresult(abiIInkOverlay_13(ptr, CurrentInkRenderer))
    fun get_Renderer(CurrentInkRenderer: CValuesRef<*>?): Int = memScoped { get_Renderer(CurrentInkRenderer?.getPointer(this)) }
    fun putref_Renderer(NewInkRenderer: CPointer<*>?): Int = checkHresult(abiIInkOverlay_14(ptr, NewInkRenderer))
    fun putref_Renderer(NewInkRenderer: CValuesRef<*>?): Int = memScoped { putref_Renderer(NewInkRenderer?.getPointer(this)) }
    fun get_Ink(Ink: CPointer<*>?): Int = checkHresult(abiIInkOverlay_15(ptr, Ink))
    fun get_Ink(Ink: CValuesRef<*>?): Int = memScoped { get_Ink(Ink?.getPointer(this)) }
    fun putref_Ink(NewInk: CPointer<*>?): Int = checkHresult(abiIInkOverlay_16(ptr, NewInk))
    fun putref_Ink(NewInk: CValuesRef<*>?): Int = memScoped { putref_Ink(NewInk?.getPointer(this)) }
    fun get_AutoRedraw(AutoRedraw: CPointer<*>?): Int = checkHresult(abiIInkOverlay_17(ptr, AutoRedraw))
    fun get_AutoRedraw(AutoRedraw: CValuesRef<*>?): Int = memScoped { get_AutoRedraw(AutoRedraw?.getPointer(this)) }
    fun put_AutoRedraw(AutoRedraw: Short): Int = checkHresult(abiIInkOverlay_18(ptr, AutoRedraw))
    fun get_CollectingInk(Collecting: CPointer<*>?): Int = checkHresult(abiIInkOverlay_19(ptr, Collecting))
    fun get_CollectingInk(Collecting: CValuesRef<*>?): Int = memScoped { get_CollectingInk(Collecting?.getPointer(this)) }
    fun get_CollectionMode(Mode: CPointer<*>?): Int = checkHresult(abiIInkOverlay_20(ptr, Mode))
    fun get_CollectionMode(Mode: CValuesRef<*>?): Int = memScoped { get_CollectionMode(Mode?.getPointer(this)) }
    fun put_CollectionMode(Mode: Int): Int = checkHresult(abiIInkOverlay_21(ptr, Mode))
    fun get_DynamicRendering(Enabled: CPointer<*>?): Int = checkHresult(abiIInkOverlay_22(ptr, Enabled))
    fun get_DynamicRendering(Enabled: CValuesRef<*>?): Int = memScoped { get_DynamicRendering(Enabled?.getPointer(this)) }
    fun put_DynamicRendering(Enabled: Short): Int = checkHresult(abiIInkOverlay_23(ptr, Enabled))
    fun get_DesiredPacketDescription(PacketGuids: CPointer<*>?): Int = checkHresult(abiIInkOverlay_24(ptr, PacketGuids))
    fun get_DesiredPacketDescription(PacketGuids: CValuesRef<*>?): Int = memScoped { get_DesiredPacketDescription(PacketGuids?.getPointer(this)) }
    fun put_DesiredPacketDescription(PacketGuids: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkOverlay_25(ptr, PacketGuids))
    fun get_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkOverlay_26(ptr, MouseIcon))
    fun get_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { get_MouseIcon(MouseIcon?.getPointer(this)) }
    fun put_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkOverlay_27(ptr, MouseIcon))
    fun put_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { put_MouseIcon(MouseIcon?.getPointer(this)) }
    fun putref_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkOverlay_28(ptr, MouseIcon))
    fun putref_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { putref_MouseIcon(MouseIcon?.getPointer(this)) }
    fun get_MousePointer(MousePointer: CPointer<*>?): Int = checkHresult(abiIInkOverlay_29(ptr, MousePointer))
    fun get_MousePointer(MousePointer: CValuesRef<*>?): Int = memScoped { get_MousePointer(MousePointer?.getPointer(this)) }
    fun put_MousePointer(MousePointer: Int): Int = checkHresult(abiIInkOverlay_30(ptr, MousePointer))
    fun get_EditingMode(EditingMode: CPointer<*>?): Int = checkHresult(abiIInkOverlay_31(ptr, EditingMode))
    fun get_EditingMode(EditingMode: CValuesRef<*>?): Int = memScoped { get_EditingMode(EditingMode?.getPointer(this)) }
    fun put_EditingMode(EditingMode: Int): Int = checkHresult(abiIInkOverlay_32(ptr, EditingMode))
    fun get_Selection(Selection: CPointer<*>?): Int = checkHresult(abiIInkOverlay_33(ptr, Selection))
    fun get_Selection(Selection: CValuesRef<*>?): Int = memScoped { get_Selection(Selection?.getPointer(this)) }
    fun put_Selection(Selection: CPointer<*>?): Int = checkHresult(abiIInkOverlay_34(ptr, Selection))
    fun put_Selection(Selection: CValuesRef<*>?): Int = memScoped { put_Selection(Selection?.getPointer(this)) }
    fun get_EraserMode(EraserMode: CPointer<*>?): Int = checkHresult(abiIInkOverlay_35(ptr, EraserMode))
    fun get_EraserMode(EraserMode: CValuesRef<*>?): Int = memScoped { get_EraserMode(EraserMode?.getPointer(this)) }
    fun put_EraserMode(EraserMode: Int): Int = checkHresult(abiIInkOverlay_36(ptr, EraserMode))
    fun get_EraserWidth(EraserWidth: CPointer<*>?): Int = checkHresult(abiIInkOverlay_37(ptr, EraserWidth))
    fun get_EraserWidth(EraserWidth: CValuesRef<*>?): Int = memScoped { get_EraserWidth(EraserWidth?.getPointer(this)) }
    fun put_EraserWidth(newEraserWidth: Int): Int = checkHresult(abiIInkOverlay_38(ptr, newEraserWidth))
    fun get_AttachMode(AttachMode: CPointer<*>?): Int = checkHresult(abiIInkOverlay_39(ptr, AttachMode))
    fun get_AttachMode(AttachMode: CValuesRef<*>?): Int = memScoped { get_AttachMode(AttachMode?.getPointer(this)) }
    fun put_AttachMode(AttachMode: Int): Int = checkHresult(abiIInkOverlay_40(ptr, AttachMode))
    fun get_Cursors(Cursors: CPointer<*>?): Int = checkHresult(abiIInkOverlay_41(ptr, Cursors))
    fun get_Cursors(Cursors: CValuesRef<*>?): Int = memScoped { get_Cursors(Cursors?.getPointer(this)) }
    fun get_MarginX(MarginX: CPointer<*>?): Int = checkHresult(abiIInkOverlay_42(ptr, MarginX))
    fun get_MarginX(MarginX: CValuesRef<*>?): Int = memScoped { get_MarginX(MarginX?.getPointer(this)) }
    fun put_MarginX(MarginX: Int): Int = checkHresult(abiIInkOverlay_43(ptr, MarginX))
    fun get_MarginY(MarginY: CPointer<*>?): Int = checkHresult(abiIInkOverlay_44(ptr, MarginY))
    fun get_MarginY(MarginY: CValuesRef<*>?): Int = memScoped { get_MarginY(MarginY?.getPointer(this)) }
    fun put_MarginY(MarginY: Int): Int = checkHresult(abiIInkOverlay_45(ptr, MarginY))
    fun get_Tablet(SingleTablet: CPointer<*>?): Int = checkHresult(abiIInkOverlay_46(ptr, SingleTablet))
    fun get_Tablet(SingleTablet: CValuesRef<*>?): Int = memScoped { get_Tablet(SingleTablet?.getPointer(this)) }
    fun get_SupportHighContrastInk(Support: CPointer<*>?): Int = checkHresult(abiIInkOverlay_47(ptr, Support))
    fun get_SupportHighContrastInk(Support: CValuesRef<*>?): Int = memScoped { get_SupportHighContrastInk(Support?.getPointer(this)) }
    fun put_SupportHighContrastInk(Support: Short): Int = checkHresult(abiIInkOverlay_48(ptr, Support))
    fun get_SupportHighContrastSelectionUI(Support: CPointer<*>?): Int = checkHresult(abiIInkOverlay_49(ptr, Support))
    fun get_SupportHighContrastSelectionUI(Support: CValuesRef<*>?): Int = memScoped { get_SupportHighContrastSelectionUI(Support?.getPointer(this)) }
    fun put_SupportHighContrastSelectionUI(Support: Short): Int = checkHresult(abiIInkOverlay_50(ptr, Support))
    fun HitTestSelection(x: Int, y: Int, SelArea: CPointer<*>?): Int = checkHresult(abiIInkOverlay_51(ptr, x, y, SelArea))
    fun HitTestSelection(x: Int, y: Int, SelArea: CValuesRef<*>?): Int = memScoped { HitTestSelection(x, y, SelArea?.getPointer(this)) }
    fun Draw(Rect: CPointer<*>?): Int = checkHresult(abiIInkOverlay_52(ptr, Rect))
    fun Draw(Rect: CValuesRef<*>?): Int = memScoped { Draw(Rect?.getPointer(this)) }
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int = checkHresult(abiIInkOverlay_53(ptr, Gesture, Listen))
    fun GetGestureStatus(Gesture: Int, Listening: CPointer<*>?): Int = checkHresult(abiIInkOverlay_54(ptr, Gesture, Listening))
    fun GetGestureStatus(Gesture: Int, Listening: CValuesRef<*>?): Int = memScoped { GetGestureStatus(Gesture, Listening?.getPointer(this)) }
    fun GetWindowInputRectangle(WindowInputRectangle: CPointer<*>?): Int = checkHresult(abiIInkOverlay_55(ptr, WindowInputRectangle))
    fun GetWindowInputRectangle(WindowInputRectangle: CValuesRef<*>?): Int = memScoped { GetWindowInputRectangle(WindowInputRectangle?.getPointer(this)) }
    fun SetWindowInputRectangle(WindowInputRectangle: CPointer<*>?): Int = checkHresult(abiIInkOverlay_56(ptr, WindowInputRectangle))
    fun SetWindowInputRectangle(WindowInputRectangle: CValuesRef<*>?): Int = memScoped { SetWindowInputRectangle(WindowInputRectangle?.getPointer(this)) }
    fun SetAllTabletsMode(UseMouseForInput: Short): Int = checkHresult(abiIInkOverlay_57(ptr, UseMouseForInput))
    fun SetSingleTabletIntegratedMode(Tablet: CPointer<*>?): Int = checkHresult(abiIInkOverlay_58(ptr, Tablet))
    fun SetSingleTabletIntegratedMode(Tablet: CValuesRef<*>?): Int = memScoped { SetSingleTabletIntegratedMode(Tablet?.getPointer(this)) }
    fun GetEventInterest(EventId: Int, Listen: CPointer<*>?): Int = checkHresult(abiIInkOverlay_59(ptr, EventId, Listen))
    fun GetEventInterest(EventId: Int, Listen: CValuesRef<*>?): Int = memScoped { GetEventInterest(EventId, Listen?.getPointer(this)) }
    fun SetEventInterest(EventId: Int, Listen: Short): Int = checkHresult(abiIInkOverlay_60(ptr, EventId, Listen))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb82a463bu, 0xc1c5u, 0x45a3u, 0x997cdeab5651b67auL)
    }
}

interface IInkOverlayImpl : windows.win32.system.com.IDispatchImpl {
    fun get_hWnd(CurrentWindow: COpaquePointer?): Int
    fun put_hWnd(NewWindow: Long): Int
    fun get_Enabled(Collecting: COpaquePointer?): Int
    fun put_Enabled(Collecting: Short): Int
    fun get_DefaultDrawingAttributes(CurrentAttributes: COpaquePointer?): Int
    fun putref_DefaultDrawingAttributes(NewAttributes: COpaquePointer?): Int
    fun get_Renderer(CurrentInkRenderer: COpaquePointer?): Int
    fun putref_Renderer(NewInkRenderer: COpaquePointer?): Int
    fun get_Ink(Ink: COpaquePointer?): Int
    fun putref_Ink(NewInk: COpaquePointer?): Int
    fun get_AutoRedraw(AutoRedraw: COpaquePointer?): Int
    fun put_AutoRedraw(AutoRedraw: Short): Int
    fun get_CollectingInk(Collecting: COpaquePointer?): Int
    fun get_CollectionMode(Mode: COpaquePointer?): Int
    fun put_CollectionMode(Mode: Int): Int
    fun get_DynamicRendering(Enabled: COpaquePointer?): Int
    fun put_DynamicRendering(Enabled: Short): Int
    fun get_DesiredPacketDescription(PacketGuids: COpaquePointer?): Int
    fun get_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun put_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun putref_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun get_MousePointer(MousePointer: COpaquePointer?): Int
    fun put_MousePointer(MousePointer: Int): Int
    fun get_EditingMode(EditingMode: COpaquePointer?): Int
    fun put_EditingMode(EditingMode: Int): Int
    fun get_Selection(Selection: COpaquePointer?): Int
    fun put_Selection(Selection: COpaquePointer?): Int
    fun get_EraserMode(EraserMode: COpaquePointer?): Int
    fun put_EraserMode(EraserMode: Int): Int
    fun get_EraserWidth(EraserWidth: COpaquePointer?): Int
    fun put_EraserWidth(newEraserWidth: Int): Int
    fun get_AttachMode(AttachMode: COpaquePointer?): Int
    fun put_AttachMode(AttachMode: Int): Int
    fun get_Cursors(Cursors: COpaquePointer?): Int
    fun get_MarginX(MarginX: COpaquePointer?): Int
    fun put_MarginX(MarginX: Int): Int
    fun get_MarginY(MarginY: COpaquePointer?): Int
    fun put_MarginY(MarginY: Int): Int
    fun get_Tablet(SingleTablet: COpaquePointer?): Int
    fun get_SupportHighContrastInk(Support: COpaquePointer?): Int
    fun put_SupportHighContrastInk(Support: Short): Int
    fun get_SupportHighContrastSelectionUI(Support: COpaquePointer?): Int
    fun put_SupportHighContrastSelectionUI(Support: Short): Int
    fun HitTestSelection(x: Int, y: Int, SelArea: COpaquePointer?): Int
    fun Draw(Rect: COpaquePointer?): Int
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int
    fun GetGestureStatus(Gesture: Int, Listening: COpaquePointer?): Int
    fun GetWindowInputRectangle(WindowInputRectangle: COpaquePointer?): Int
    fun SetWindowInputRectangle(WindowInputRectangle: COpaquePointer?): Int
    fun SetAllTabletsMode(UseMouseForInput: Short): Int
    fun SetSingleTabletIntegratedMode(Tablet: COpaquePointer?): Int
    fun GetEventInterest(EventId: Int, Listen: COpaquePointer?): Int
    fun SetEventInterest(EventId: Int, Listen: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb82a463bu, 0xc1c5u, 0x45a3u, 0x997cdeab5651b67auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb82a463bu, 0xc1c5u, 0x45a3u, 0x997cdeab5651b67auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_hWnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IInkOverlayImpl).put_hWnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkOverlayImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_DefaultDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).putref_DefaultDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_Renderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).putref_Renderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).putref_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_AutoRedraw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkOverlayImpl).put_AutoRedraw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_CollectingInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_CollectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_CollectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_DynamicRendering(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkOverlayImpl).put_DynamicRendering(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_DesiredPacketDescription(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).put_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).putref_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_EditingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_EditingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_Selection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).put_Selection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_EraserMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_EraserMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_EraserWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_EraserWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_AttachMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_AttachMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_Cursors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_MarginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_MarginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_MarginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkOverlayImpl).put_MarginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_Tablet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_SupportHighContrastInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkOverlayImpl).put_SupportHighContrastInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).get_SupportHighContrastSelectionUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkOverlayImpl).put_SupportHighContrastSelectionUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).HitTestSelection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).Draw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkOverlayImpl).SetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).GetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).GetWindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).SetWindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkOverlayImpl).SetAllTabletsMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).SetSingleTabletIntegratedMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkOverlayImpl).GetEventInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkOverlayImpl).SetEventInterest(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkPicture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_22(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkPicture_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_41(self: COpaquePointer?, a0: UInt): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_47(self: COpaquePointer?, a0: Int): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPicture_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_50(self: COpaquePointer?, a0: Short): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_52(self: COpaquePointer?, a0: Short): Int = method(self, 52).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_53(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInkPicture_54(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIInkPicture_55(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkPicture_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_58(self: COpaquePointer?, a0: Short): Int = method(self, 58).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_60(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkPicture_61(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 61).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIInkPicture_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_63(self: COpaquePointer?, a0: Short): Int = method(self, 63).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPicture_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPicture_65(self: COpaquePointer?, a0: Short): Int = method(self, 65).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IInkPicture(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_hWnd(CurrentWindow: CPointer<*>?): Int = checkHresult(abiIInkPicture_7(ptr, CurrentWindow))
    fun get_hWnd(CurrentWindow: CValuesRef<*>?): Int = memScoped { get_hWnd(CurrentWindow?.getPointer(this)) }
    fun get_DefaultDrawingAttributes(CurrentAttributes: CPointer<*>?): Int = checkHresult(abiIInkPicture_8(ptr, CurrentAttributes))
    fun get_DefaultDrawingAttributes(CurrentAttributes: CValuesRef<*>?): Int = memScoped { get_DefaultDrawingAttributes(CurrentAttributes?.getPointer(this)) }
    fun putref_DefaultDrawingAttributes(NewAttributes: CPointer<*>?): Int = checkHresult(abiIInkPicture_9(ptr, NewAttributes))
    fun putref_DefaultDrawingAttributes(NewAttributes: CValuesRef<*>?): Int = memScoped { putref_DefaultDrawingAttributes(NewAttributes?.getPointer(this)) }
    fun get_Renderer(CurrentInkRenderer: CPointer<*>?): Int = checkHresult(abiIInkPicture_10(ptr, CurrentInkRenderer))
    fun get_Renderer(CurrentInkRenderer: CValuesRef<*>?): Int = memScoped { get_Renderer(CurrentInkRenderer?.getPointer(this)) }
    fun putref_Renderer(NewInkRenderer: CPointer<*>?): Int = checkHresult(abiIInkPicture_11(ptr, NewInkRenderer))
    fun putref_Renderer(NewInkRenderer: CValuesRef<*>?): Int = memScoped { putref_Renderer(NewInkRenderer?.getPointer(this)) }
    fun get_Ink(Ink: CPointer<*>?): Int = checkHresult(abiIInkPicture_12(ptr, Ink))
    fun get_Ink(Ink: CValuesRef<*>?): Int = memScoped { get_Ink(Ink?.getPointer(this)) }
    fun putref_Ink(NewInk: CPointer<*>?): Int = checkHresult(abiIInkPicture_13(ptr, NewInk))
    fun putref_Ink(NewInk: CValuesRef<*>?): Int = memScoped { putref_Ink(NewInk?.getPointer(this)) }
    fun get_AutoRedraw(AutoRedraw: CPointer<*>?): Int = checkHresult(abiIInkPicture_14(ptr, AutoRedraw))
    fun get_AutoRedraw(AutoRedraw: CValuesRef<*>?): Int = memScoped { get_AutoRedraw(AutoRedraw?.getPointer(this)) }
    fun put_AutoRedraw(AutoRedraw: Short): Int = checkHresult(abiIInkPicture_15(ptr, AutoRedraw))
    fun get_CollectingInk(Collecting: CPointer<*>?): Int = checkHresult(abiIInkPicture_16(ptr, Collecting))
    fun get_CollectingInk(Collecting: CValuesRef<*>?): Int = memScoped { get_CollectingInk(Collecting?.getPointer(this)) }
    fun get_CollectionMode(Mode: CPointer<*>?): Int = checkHresult(abiIInkPicture_17(ptr, Mode))
    fun get_CollectionMode(Mode: CValuesRef<*>?): Int = memScoped { get_CollectionMode(Mode?.getPointer(this)) }
    fun put_CollectionMode(Mode: Int): Int = checkHresult(abiIInkPicture_18(ptr, Mode))
    fun get_DynamicRendering(Enabled: CPointer<*>?): Int = checkHresult(abiIInkPicture_19(ptr, Enabled))
    fun get_DynamicRendering(Enabled: CValuesRef<*>?): Int = memScoped { get_DynamicRendering(Enabled?.getPointer(this)) }
    fun put_DynamicRendering(Enabled: Short): Int = checkHresult(abiIInkPicture_20(ptr, Enabled))
    fun get_DesiredPacketDescription(PacketGuids: CPointer<*>?): Int = checkHresult(abiIInkPicture_21(ptr, PacketGuids))
    fun get_DesiredPacketDescription(PacketGuids: CValuesRef<*>?): Int = memScoped { get_DesiredPacketDescription(PacketGuids?.getPointer(this)) }
    fun put_DesiredPacketDescription(PacketGuids: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkPicture_22(ptr, PacketGuids))
    fun get_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkPicture_23(ptr, MouseIcon))
    fun get_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { get_MouseIcon(MouseIcon?.getPointer(this)) }
    fun put_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkPicture_24(ptr, MouseIcon))
    fun put_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { put_MouseIcon(MouseIcon?.getPointer(this)) }
    fun putref_MouseIcon(MouseIcon: CPointer<*>?): Int = checkHresult(abiIInkPicture_25(ptr, MouseIcon))
    fun putref_MouseIcon(MouseIcon: CValuesRef<*>?): Int = memScoped { putref_MouseIcon(MouseIcon?.getPointer(this)) }
    fun get_MousePointer(MousePointer: CPointer<*>?): Int = checkHresult(abiIInkPicture_26(ptr, MousePointer))
    fun get_MousePointer(MousePointer: CValuesRef<*>?): Int = memScoped { get_MousePointer(MousePointer?.getPointer(this)) }
    fun put_MousePointer(MousePointer: Int): Int = checkHresult(abiIInkPicture_27(ptr, MousePointer))
    fun get_EditingMode(EditingMode: CPointer<*>?): Int = checkHresult(abiIInkPicture_28(ptr, EditingMode))
    fun get_EditingMode(EditingMode: CValuesRef<*>?): Int = memScoped { get_EditingMode(EditingMode?.getPointer(this)) }
    fun put_EditingMode(EditingMode: Int): Int = checkHresult(abiIInkPicture_29(ptr, EditingMode))
    fun get_Selection(Selection: CPointer<*>?): Int = checkHresult(abiIInkPicture_30(ptr, Selection))
    fun get_Selection(Selection: CValuesRef<*>?): Int = memScoped { get_Selection(Selection?.getPointer(this)) }
    fun put_Selection(Selection: CPointer<*>?): Int = checkHresult(abiIInkPicture_31(ptr, Selection))
    fun put_Selection(Selection: CValuesRef<*>?): Int = memScoped { put_Selection(Selection?.getPointer(this)) }
    fun get_EraserMode(EraserMode: CPointer<*>?): Int = checkHresult(abiIInkPicture_32(ptr, EraserMode))
    fun get_EraserMode(EraserMode: CValuesRef<*>?): Int = memScoped { get_EraserMode(EraserMode?.getPointer(this)) }
    fun put_EraserMode(EraserMode: Int): Int = checkHresult(abiIInkPicture_33(ptr, EraserMode))
    fun get_EraserWidth(EraserWidth: CPointer<*>?): Int = checkHresult(abiIInkPicture_34(ptr, EraserWidth))
    fun get_EraserWidth(EraserWidth: CValuesRef<*>?): Int = memScoped { get_EraserWidth(EraserWidth?.getPointer(this)) }
    fun put_EraserWidth(newEraserWidth: Int): Int = checkHresult(abiIInkPicture_35(ptr, newEraserWidth))
    fun putref_Picture(pPicture: CPointer<*>?): Int = checkHresult(abiIInkPicture_36(ptr, pPicture))
    fun putref_Picture(pPicture: CValuesRef<*>?): Int = memScoped { putref_Picture(pPicture?.getPointer(this)) }
    fun put_Picture(pPicture: CPointer<*>?): Int = checkHresult(abiIInkPicture_37(ptr, pPicture))
    fun put_Picture(pPicture: CValuesRef<*>?): Int = memScoped { put_Picture(pPicture?.getPointer(this)) }
    fun get_Picture(ppPicture: CPointer<*>?): Int = checkHresult(abiIInkPicture_38(ptr, ppPicture))
    fun get_Picture(ppPicture: CValuesRef<*>?): Int = memScoped { get_Picture(ppPicture?.getPointer(this)) }
    fun put_SizeMode(smNewSizeMode: Int): Int = checkHresult(abiIInkPicture_39(ptr, smNewSizeMode))
    fun get_SizeMode(smSizeMode: CPointer<*>?): Int = checkHresult(abiIInkPicture_40(ptr, smSizeMode))
    fun get_SizeMode(smSizeMode: CValuesRef<*>?): Int = memScoped { get_SizeMode(smSizeMode?.getPointer(this)) }
    fun put_BackColor(newColor: UInt): Int = checkHresult(abiIInkPicture_41(ptr, newColor))
    fun get_BackColor(pColor: CPointer<*>?): Int = checkHresult(abiIInkPicture_42(ptr, pColor))
    fun get_BackColor(pColor: CValuesRef<*>?): Int = memScoped { get_BackColor(pColor?.getPointer(this)) }
    fun get_Cursors(Cursors: CPointer<*>?): Int = checkHresult(abiIInkPicture_43(ptr, Cursors))
    fun get_Cursors(Cursors: CValuesRef<*>?): Int = memScoped { get_Cursors(Cursors?.getPointer(this)) }
    fun get_MarginX(MarginX: CPointer<*>?): Int = checkHresult(abiIInkPicture_44(ptr, MarginX))
    fun get_MarginX(MarginX: CValuesRef<*>?): Int = memScoped { get_MarginX(MarginX?.getPointer(this)) }
    fun put_MarginX(MarginX: Int): Int = checkHresult(abiIInkPicture_45(ptr, MarginX))
    fun get_MarginY(MarginY: CPointer<*>?): Int = checkHresult(abiIInkPicture_46(ptr, MarginY))
    fun get_MarginY(MarginY: CValuesRef<*>?): Int = memScoped { get_MarginY(MarginY?.getPointer(this)) }
    fun put_MarginY(MarginY: Int): Int = checkHresult(abiIInkPicture_47(ptr, MarginY))
    fun get_Tablet(SingleTablet: CPointer<*>?): Int = checkHresult(abiIInkPicture_48(ptr, SingleTablet))
    fun get_Tablet(SingleTablet: CValuesRef<*>?): Int = memScoped { get_Tablet(SingleTablet?.getPointer(this)) }
    fun get_SupportHighContrastInk(Support: CPointer<*>?): Int = checkHresult(abiIInkPicture_49(ptr, Support))
    fun get_SupportHighContrastInk(Support: CValuesRef<*>?): Int = memScoped { get_SupportHighContrastInk(Support?.getPointer(this)) }
    fun put_SupportHighContrastInk(Support: Short): Int = checkHresult(abiIInkPicture_50(ptr, Support))
    fun get_SupportHighContrastSelectionUI(Support: CPointer<*>?): Int = checkHresult(abiIInkPicture_51(ptr, Support))
    fun get_SupportHighContrastSelectionUI(Support: CValuesRef<*>?): Int = memScoped { get_SupportHighContrastSelectionUI(Support?.getPointer(this)) }
    fun put_SupportHighContrastSelectionUI(Support: Short): Int = checkHresult(abiIInkPicture_52(ptr, Support))
    fun HitTestSelection(x: Int, y: Int, SelArea: CPointer<*>?): Int = checkHresult(abiIInkPicture_53(ptr, x, y, SelArea))
    fun HitTestSelection(x: Int, y: Int, SelArea: CValuesRef<*>?): Int = memScoped { HitTestSelection(x, y, SelArea?.getPointer(this)) }
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int = checkHresult(abiIInkPicture_54(ptr, Gesture, Listen))
    fun GetGestureStatus(Gesture: Int, Listening: CPointer<*>?): Int = checkHresult(abiIInkPicture_55(ptr, Gesture, Listening))
    fun GetGestureStatus(Gesture: Int, Listening: CValuesRef<*>?): Int = memScoped { GetGestureStatus(Gesture, Listening?.getPointer(this)) }
    fun GetWindowInputRectangle(WindowInputRectangle: CPointer<*>?): Int = checkHresult(abiIInkPicture_56(ptr, WindowInputRectangle))
    fun GetWindowInputRectangle(WindowInputRectangle: CValuesRef<*>?): Int = memScoped { GetWindowInputRectangle(WindowInputRectangle?.getPointer(this)) }
    fun SetWindowInputRectangle(WindowInputRectangle: CPointer<*>?): Int = checkHresult(abiIInkPicture_57(ptr, WindowInputRectangle))
    fun SetWindowInputRectangle(WindowInputRectangle: CValuesRef<*>?): Int = memScoped { SetWindowInputRectangle(WindowInputRectangle?.getPointer(this)) }
    fun SetAllTabletsMode(UseMouseForInput: Short): Int = checkHresult(abiIInkPicture_58(ptr, UseMouseForInput))
    fun SetSingleTabletIntegratedMode(Tablet: CPointer<*>?): Int = checkHresult(abiIInkPicture_59(ptr, Tablet))
    fun SetSingleTabletIntegratedMode(Tablet: CValuesRef<*>?): Int = memScoped { SetSingleTabletIntegratedMode(Tablet?.getPointer(this)) }
    fun GetEventInterest(EventId: Int, Listen: CPointer<*>?): Int = checkHresult(abiIInkPicture_60(ptr, EventId, Listen))
    fun GetEventInterest(EventId: Int, Listen: CValuesRef<*>?): Int = memScoped { GetEventInterest(EventId, Listen?.getPointer(this)) }
    fun SetEventInterest(EventId: Int, Listen: Short): Int = checkHresult(abiIInkPicture_61(ptr, EventId, Listen))
    fun get_InkEnabled(Collecting: CPointer<*>?): Int = checkHresult(abiIInkPicture_62(ptr, Collecting))
    fun get_InkEnabled(Collecting: CValuesRef<*>?): Int = memScoped { get_InkEnabled(Collecting?.getPointer(this)) }
    fun put_InkEnabled(Collecting: Short): Int = checkHresult(abiIInkPicture_63(ptr, Collecting))
    fun get_Enabled(pbool: CPointer<*>?): Int = checkHresult(abiIInkPicture_64(ptr, pbool))
    fun get_Enabled(pbool: CValuesRef<*>?): Int = memScoped { get_Enabled(pbool?.getPointer(this)) }
    fun put_Enabled(vbool: Short): Int = checkHresult(abiIInkPicture_65(ptr, vbool))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe85662e0u, 0x379au, 0x40d7u, 0x9b5c757d233f9923uL)
    }
}

interface IInkPictureImpl : windows.win32.system.com.IDispatchImpl {
    fun get_hWnd(CurrentWindow: COpaquePointer?): Int
    fun get_DefaultDrawingAttributes(CurrentAttributes: COpaquePointer?): Int
    fun putref_DefaultDrawingAttributes(NewAttributes: COpaquePointer?): Int
    fun get_Renderer(CurrentInkRenderer: COpaquePointer?): Int
    fun putref_Renderer(NewInkRenderer: COpaquePointer?): Int
    fun get_Ink(Ink: COpaquePointer?): Int
    fun putref_Ink(NewInk: COpaquePointer?): Int
    fun get_AutoRedraw(AutoRedraw: COpaquePointer?): Int
    fun put_AutoRedraw(AutoRedraw: Short): Int
    fun get_CollectingInk(Collecting: COpaquePointer?): Int
    fun get_CollectionMode(Mode: COpaquePointer?): Int
    fun put_CollectionMode(Mode: Int): Int
    fun get_DynamicRendering(Enabled: COpaquePointer?): Int
    fun put_DynamicRendering(Enabled: Short): Int
    fun get_DesiredPacketDescription(PacketGuids: COpaquePointer?): Int
    fun get_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun put_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun putref_MouseIcon(MouseIcon: COpaquePointer?): Int
    fun get_MousePointer(MousePointer: COpaquePointer?): Int
    fun put_MousePointer(MousePointer: Int): Int
    fun get_EditingMode(EditingMode: COpaquePointer?): Int
    fun put_EditingMode(EditingMode: Int): Int
    fun get_Selection(Selection: COpaquePointer?): Int
    fun put_Selection(Selection: COpaquePointer?): Int
    fun get_EraserMode(EraserMode: COpaquePointer?): Int
    fun put_EraserMode(EraserMode: Int): Int
    fun get_EraserWidth(EraserWidth: COpaquePointer?): Int
    fun put_EraserWidth(newEraserWidth: Int): Int
    fun putref_Picture(pPicture: COpaquePointer?): Int
    fun put_Picture(pPicture: COpaquePointer?): Int
    fun get_Picture(ppPicture: COpaquePointer?): Int
    fun put_SizeMode(smNewSizeMode: Int): Int
    fun get_SizeMode(smSizeMode: COpaquePointer?): Int
    fun put_BackColor(newColor: UInt): Int
    fun get_BackColor(pColor: COpaquePointer?): Int
    fun get_Cursors(Cursors: COpaquePointer?): Int
    fun get_MarginX(MarginX: COpaquePointer?): Int
    fun put_MarginX(MarginX: Int): Int
    fun get_MarginY(MarginY: COpaquePointer?): Int
    fun put_MarginY(MarginY: Int): Int
    fun get_Tablet(SingleTablet: COpaquePointer?): Int
    fun get_SupportHighContrastInk(Support: COpaquePointer?): Int
    fun put_SupportHighContrastInk(Support: Short): Int
    fun get_SupportHighContrastSelectionUI(Support: COpaquePointer?): Int
    fun put_SupportHighContrastSelectionUI(Support: Short): Int
    fun HitTestSelection(x: Int, y: Int, SelArea: COpaquePointer?): Int
    fun SetGestureStatus(Gesture: Int, Listen: Short): Int
    fun GetGestureStatus(Gesture: Int, Listening: COpaquePointer?): Int
    fun GetWindowInputRectangle(WindowInputRectangle: COpaquePointer?): Int
    fun SetWindowInputRectangle(WindowInputRectangle: COpaquePointer?): Int
    fun SetAllTabletsMode(UseMouseForInput: Short): Int
    fun SetSingleTabletIntegratedMode(Tablet: COpaquePointer?): Int
    fun GetEventInterest(EventId: Int, Listen: COpaquePointer?): Int
    fun SetEventInterest(EventId: Int, Listen: Short): Int
    fun get_InkEnabled(Collecting: COpaquePointer?): Int
    fun put_InkEnabled(Collecting: Short): Int
    fun get_Enabled(pbool: COpaquePointer?): Int
    fun put_Enabled(vbool: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe85662e0u, 0x379au, 0x40d7u, 0x9b5c757d233f9923uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe85662e0u, 0x379au, 0x40d7u, 0x9b5c757d233f9923uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_hWnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_DefaultDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).putref_DefaultDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Renderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).putref_Renderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).putref_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_AutoRedraw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).put_AutoRedraw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_CollectingInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_CollectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_CollectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_DynamicRendering(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).put_DynamicRendering(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_DesiredPacketDescription(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).put_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).putref_MouseIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_MousePointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_EditingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_EditingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Selection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).put_Selection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_EraserMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_EraserMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_EraserWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_EraserWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).putref_Picture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).put_Picture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Picture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_SizeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_SizeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInkPictureImpl).put_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Cursors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_MarginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_MarginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_MarginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkPictureImpl).put_MarginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Tablet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_SupportHighContrastInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).put_SupportHighContrastInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_SupportHighContrastSelectionUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).put_SupportHighContrastSelectionUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).HitTestSelection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkPictureImpl).SetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).GetGestureStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).GetWindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).SetWindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).SetAllTabletsMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).SetSingleTabletIntegratedMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).GetEventInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IInkPictureImpl).SetEventInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_InkEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).put_InkEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkPictureImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IInkPictureImpl).put_Enabled(a0) } },
            ))
        }
    }
}

private fun abiIInkRecognitionAlternate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternate_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkRecognitionAlternate_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIInkRecognitionAlternate_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIInkRecognitionAlternate_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkRecognitionAlternate_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInkRecognitionAlternate(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_String(RecoString: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_7(ptr, RecoString))
    fun get_String(RecoString: CValuesRef<*>?): Int = memScoped { get_String(RecoString?.getPointer(this)) }
    fun get_Confidence(Confidence: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_8(ptr, Confidence))
    fun get_Confidence(Confidence: CValuesRef<*>?): Int = memScoped { get_Confidence(Confidence?.getPointer(this)) }
    fun get_Baseline(Baseline: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_9(ptr, Baseline))
    fun get_Baseline(Baseline: CValuesRef<*>?): Int = memScoped { get_Baseline(Baseline?.getPointer(this)) }
    fun get_Midline(Midline: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_10(ptr, Midline))
    fun get_Midline(Midline: CValuesRef<*>?): Int = memScoped { get_Midline(Midline?.getPointer(this)) }
    fun get_Ascender(Ascender: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_11(ptr, Ascender))
    fun get_Ascender(Ascender: CValuesRef<*>?): Int = memScoped { get_Ascender(Ascender?.getPointer(this)) }
    fun get_Descender(Descender: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_12(ptr, Descender))
    fun get_Descender(Descender: CValuesRef<*>?): Int = memScoped { get_Descender(Descender?.getPointer(this)) }
    fun get_LineNumber(LineNumber: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_13(ptr, LineNumber))
    fun get_LineNumber(LineNumber: CValuesRef<*>?): Int = memScoped { get_LineNumber(LineNumber?.getPointer(this)) }
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_14(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun get_LineAlternates(LineAlternates: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_15(ptr, LineAlternates))
    fun get_LineAlternates(LineAlternates: CValuesRef<*>?): Int = memScoped { get_LineAlternates(LineAlternates?.getPointer(this)) }
    fun get_ConfidenceAlternates(ConfidenceAlternates: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_16(ptr, ConfidenceAlternates))
    fun get_ConfidenceAlternates(ConfidenceAlternates: CValuesRef<*>?): Int = memScoped { get_ConfidenceAlternates(ConfidenceAlternates?.getPointer(this)) }
    fun GetStrokesFromStrokeRanges(Strokes: CPointer<*>?, GetStrokesFromStrokeRanges: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_17(ptr, Strokes, GetStrokesFromStrokeRanges))
    fun GetStrokesFromStrokeRanges(Strokes: CValuesRef<*>?, GetStrokesFromStrokeRanges: CValuesRef<*>?): Int = memScoped { GetStrokesFromStrokeRanges(Strokes?.getPointer(this), GetStrokesFromStrokeRanges?.getPointer(this)) }
    fun GetStrokesFromTextRange(selectionStart: CPointer<*>?, selectionLength: CPointer<*>?, GetStrokesFromTextRange: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_18(ptr, selectionStart, selectionLength, GetStrokesFromTextRange))
    fun GetStrokesFromTextRange(selectionStart: CValuesRef<*>?, selectionLength: CValuesRef<*>?, GetStrokesFromTextRange: CValuesRef<*>?): Int = memScoped { GetStrokesFromTextRange(selectionStart?.getPointer(this), selectionLength?.getPointer(this), GetStrokesFromTextRange?.getPointer(this)) }
    fun GetTextRangeFromStrokes(Strokes: CPointer<*>?, selectionStart: CPointer<*>?, selectionLength: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_19(ptr, Strokes, selectionStart, selectionLength))
    fun GetTextRangeFromStrokes(Strokes: CValuesRef<*>?, selectionStart: CValuesRef<*>?, selectionLength: CValuesRef<*>?): Int = memScoped { GetTextRangeFromStrokes(Strokes?.getPointer(this), selectionStart?.getPointer(this), selectionLength?.getPointer(this)) }
    fun AlternatesWithConstantPropertyValues(PropertyType: CPointer<*>?, AlternatesWithConstantPropertyValues: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_20(ptr, PropertyType, AlternatesWithConstantPropertyValues))
    fun AlternatesWithConstantPropertyValues(PropertyType: CValuesRef<*>?, AlternatesWithConstantPropertyValues: CValuesRef<*>?): Int = memScoped { AlternatesWithConstantPropertyValues(PropertyType?.getPointer(this), AlternatesWithConstantPropertyValues?.getPointer(this)) }
    fun GetPropertyValue(PropertyType: CPointer<*>?, PropertyValue: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternate_21(ptr, PropertyType, PropertyValue))
    fun GetPropertyValue(PropertyType: CValuesRef<*>?, PropertyValue: CValuesRef<*>?): Int = memScoped { GetPropertyValue(PropertyType?.getPointer(this), PropertyValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e660adu, 0x77e4u, 0x429bu, 0xadda873780d1fc4auL)
    }
}

interface IInkRecognitionAlternateImpl : windows.win32.system.com.IDispatchImpl {
    fun get_String(RecoString: COpaquePointer?): Int
    fun get_Confidence(Confidence: COpaquePointer?): Int
    fun get_Baseline(Baseline: COpaquePointer?): Int
    fun get_Midline(Midline: COpaquePointer?): Int
    fun get_Ascender(Ascender: COpaquePointer?): Int
    fun get_Descender(Descender: COpaquePointer?): Int
    fun get_LineNumber(LineNumber: COpaquePointer?): Int
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun get_LineAlternates(LineAlternates: COpaquePointer?): Int
    fun get_ConfidenceAlternates(ConfidenceAlternates: COpaquePointer?): Int
    fun GetStrokesFromStrokeRanges(Strokes: COpaquePointer?, GetStrokesFromStrokeRanges: COpaquePointer?): Int
    fun GetStrokesFromTextRange(selectionStart: COpaquePointer?, selectionLength: COpaquePointer?, GetStrokesFromTextRange: COpaquePointer?): Int
    fun GetTextRangeFromStrokes(Strokes: COpaquePointer?, selectionStart: COpaquePointer?, selectionLength: COpaquePointer?): Int
    fun AlternatesWithConstantPropertyValues(PropertyType: COpaquePointer?, AlternatesWithConstantPropertyValues: COpaquePointer?): Int
    fun GetPropertyValue(PropertyType: COpaquePointer?, PropertyValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e660adu, 0x77e4u, 0x429bu, 0xadda873780d1fc4auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7e660adu, 0x77e4u, 0x429bu, 0xadda873780d1fc4auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_String(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_Confidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_Baseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_Midline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_Ascender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_Descender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_LineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_LineAlternates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).get_ConfidenceAlternates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetStrokesFromStrokeRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetStrokesFromTextRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetTextRangeFromStrokes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).AlternatesWithConstantPropertyValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternateImpl).GetPropertyValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkRecognitionAlternates_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternates_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternates_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionAlternates_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInkRecognitionAlternates(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternates_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternates_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternates_9(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun Item(Index: Int, InkRecoAlternate: CPointer<*>?): Int = checkHresult(abiIInkRecognitionAlternates_10(ptr, Index, InkRecoAlternate))
    fun Item(Index: Int, InkRecoAlternate: CValuesRef<*>?): Int = memScoped { Item(Index, InkRecoAlternate?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x286a167fu, 0x9f19u, 0x4c61u, 0x9d534f07be622b84uL)
    }
}

interface IInkRecognitionAlternatesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun Item(Index: Int, InkRecoAlternate: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x286a167fu, 0x9f19u, 0x4c61u, 0x9d534f07be622b84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x286a167fu, 0x9f19u, 0x4c61u, 0x9d534f07be622b84uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognitionAlternatesImpl).Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkRecognitionResult_7_71608(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionResult_8_71609(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionResult_11(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIInkRecognitionResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionResult_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkRecognitionResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_TopString(TopString: CPointer<*>?): Int = checkHresult(abiIInkRecognitionResult_7_71608(ptr, TopString))
    fun get_TopString(TopString: CValuesRef<*>?): Int = memScoped { get_TopString(TopString?.getPointer(this)) }
    fun get_TopAlternate(TopAlternate: CPointer<*>?): Int = checkHresult(abiIInkRecognitionResult_8_71609(ptr, TopAlternate))
    fun get_TopAlternate(TopAlternate: CValuesRef<*>?): Int = memScoped { get_TopAlternate(TopAlternate?.getPointer(this)) }
    fun get_TopConfidence(TopConfidence: CPointer<*>?): Int = checkHresult(abiIInkRecognitionResult_9(ptr, TopConfidence))
    fun get_TopConfidence(TopConfidence: CValuesRef<*>?): Int = memScoped { get_TopConfidence(TopConfidence?.getPointer(this)) }
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkRecognitionResult_10(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun AlternatesFromSelection(selectionStart: Int, selectionLength: Int, maximumAlternates: Int, AlternatesFromSelection: CPointer<*>?): Int = checkHresult(abiIInkRecognitionResult_11(ptr, selectionStart, selectionLength, maximumAlternates, AlternatesFromSelection))
    fun AlternatesFromSelection(selectionStart: Int, selectionLength: Int, maximumAlternates: Int, AlternatesFromSelection: CValuesRef<*>?): Int = memScoped { AlternatesFromSelection(selectionStart, selectionLength, maximumAlternates, AlternatesFromSelection?.getPointer(this)) }
    fun ModifyTopAlternate(Alternate: CPointer<*>?): Int = checkHresult(abiIInkRecognitionResult_12(ptr, Alternate))
    fun ModifyTopAlternate(Alternate: CValuesRef<*>?): Int = memScoped { ModifyTopAlternate(Alternate?.getPointer(this)) }
    fun SetResultOnStrokes(): Int = checkHresult(abiIInkRecognitionResult_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bc129a8u, 0x86cdu, 0x45adu, 0xbde8e0d32d61c16duL)
    }
}

interface IInkRecognitionResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_TopString(TopString: COpaquePointer?): Int
    fun get_TopAlternate(TopAlternate: COpaquePointer?): Int
    fun get_TopConfidence(TopConfidence: COpaquePointer?): Int
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun AlternatesFromSelection(selectionStart: Int, selectionLength: Int, maximumAlternates: Int, AlternatesFromSelection: COpaquePointer?): Int
    fun ModifyTopAlternate(Alternate: COpaquePointer?): Int
    fun SetResultOnStrokes(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bc129a8u, 0x86cdu, 0x45adu, 0xbde8e0d32d61c16duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bc129a8u, 0x86cdu, 0x45adu, 0xbde8e0d32d61c16duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).get_TopString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).get_TopAlternate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).get_TopConfidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).AlternatesFromSelection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).ModifyTopAlternate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkRecognitionResultImpl).SetResultOnStrokes() } },
            ))
        }
    }
}

private fun abiIInkRecognizer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkRecognizer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Vendor(Vendor: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_8(ptr, Vendor))
    fun get_Vendor(Vendor: CValuesRef<*>?): Int = memScoped { get_Vendor(Vendor?.getPointer(this)) }
    fun get_Capabilities(CapabilitiesFlags: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_9(ptr, CapabilitiesFlags))
    fun get_Capabilities(CapabilitiesFlags: CValuesRef<*>?): Int = memScoped { get_Capabilities(CapabilitiesFlags?.getPointer(this)) }
    fun get_Languages(Languages: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_10(ptr, Languages))
    fun get_Languages(Languages: CValuesRef<*>?): Int = memScoped { get_Languages(Languages?.getPointer(this)) }
    fun get_SupportedProperties(SupportedProperties: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_11(ptr, SupportedProperties))
    fun get_SupportedProperties(SupportedProperties: CValuesRef<*>?): Int = memScoped { get_SupportedProperties(SupportedProperties?.getPointer(this)) }
    fun get_PreferredPacketDescription(PreferredPacketDescription: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_12(ptr, PreferredPacketDescription))
    fun get_PreferredPacketDescription(PreferredPacketDescription: CValuesRef<*>?): Int = memScoped { get_PreferredPacketDescription(PreferredPacketDescription?.getPointer(this)) }
    fun CreateRecognizerContext(Context: CPointer<*>?): Int = checkHresult(abiIInkRecognizer_13(ptr, Context))
    fun CreateRecognizerContext(Context: CValuesRef<*>?): Int = memScoped { CreateRecognizerContext(Context?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x782bf7cfu, 0x34bu, 0x4396u, 0x8a323a1833cf6b56uL)
    }
}

interface IInkRecognizerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Vendor(Vendor: COpaquePointer?): Int
    fun get_Capabilities(CapabilitiesFlags: COpaquePointer?): Int
    fun get_Languages(Languages: COpaquePointer?): Int
    fun get_SupportedProperties(SupportedProperties: COpaquePointer?): Int
    fun get_PreferredPacketDescription(PreferredPacketDescription: COpaquePointer?): Int
    fun CreateRecognizerContext(Context: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x782bf7cfu, 0x34bu, 0x4396u, 0x8a323a1833cf6b56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x782bf7cfu, 0x34bu, 0x4396u, 0x8a323a1833cf6b56uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).get_Vendor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).get_Capabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).get_SupportedProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).get_PreferredPacketDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerImpl).CreateRecognizerContext(a0) } },
            ))
        }
    }
}

private fun abiIInkRecognizer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizer2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkRecognizer2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(pbstrId: CPointer<*>?): Int = checkHresult(abiIInkRecognizer2_7(ptr, pbstrId))
    fun get_Id(pbstrId: CValuesRef<*>?): Int = memScoped { get_Id(pbstrId?.getPointer(this)) }
    fun get_UnicodeRanges(UnicodeRanges: CPointer<*>?): Int = checkHresult(abiIInkRecognizer2_8(ptr, UnicodeRanges))
    fun get_UnicodeRanges(UnicodeRanges: CValuesRef<*>?): Int = memScoped { get_UnicodeRanges(UnicodeRanges?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6110118au, 0x3a75u, 0x4ad6u, 0xb2aa04b2b72bbe65uL)
    }
}

interface IInkRecognizer2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(pbstrId: COpaquePointer?): Int
    fun get_UnicodeRanges(UnicodeRanges: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6110118au, 0x3a75u, 0x4ad6u, 0xb2aa04b2b72bbe65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6110118au, 0x3a75u, 0x4ad6u, 0xb2aa04b2b72bbe65uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizer2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognizer2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognizer2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognizer2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizer2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizer2Impl).get_UnicodeRanges(a0) } },
            ))
        }
    }
}

private fun abiIInkRecognizerContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRecognizerContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRecognizerContext_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkRecognizerContext_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkRecognizerContext_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkRecognizerContext_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkRecognizerContext_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIInkRecognizerContext_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInkRecognizerContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_7(ptr, Strokes))
    fun get_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { get_Strokes(Strokes?.getPointer(this)) }
    fun putref_Strokes(Strokes: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_8(ptr, Strokes))
    fun putref_Strokes(Strokes: CValuesRef<*>?): Int = memScoped { putref_Strokes(Strokes?.getPointer(this)) }
    fun get_CharacterAutoCompletionMode(Mode: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_9(ptr, Mode))
    fun get_CharacterAutoCompletionMode(Mode: CValuesRef<*>?): Int = memScoped { get_CharacterAutoCompletionMode(Mode?.getPointer(this)) }
    fun put_CharacterAutoCompletionMode(Mode: Int): Int = checkHresult(abiIInkRecognizerContext_10(ptr, Mode))
    fun get_Factoid(Factoid: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_11(ptr, Factoid))
    fun get_Factoid(Factoid: CValuesRef<*>?): Int = memScoped { get_Factoid(Factoid?.getPointer(this)) }
    fun put_Factoid(factoid: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_12(ptr, factoid))
    fun put_Factoid(factoid: CValuesRef<*>?): Int = memScoped { put_Factoid(factoid?.getPointer(this)) }
    fun get_Guide(RecognizerGuide: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_13(ptr, RecognizerGuide))
    fun get_Guide(RecognizerGuide: CValuesRef<*>?): Int = memScoped { get_Guide(RecognizerGuide?.getPointer(this)) }
    fun putref_Guide(RecognizerGuide: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_14(ptr, RecognizerGuide))
    fun putref_Guide(RecognizerGuide: CValuesRef<*>?): Int = memScoped { putref_Guide(RecognizerGuide?.getPointer(this)) }
    fun get_PrefixText(Prefix: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_15(ptr, Prefix))
    fun get_PrefixText(Prefix: CValuesRef<*>?): Int = memScoped { get_PrefixText(Prefix?.getPointer(this)) }
    fun put_PrefixText(Prefix: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_16(ptr, Prefix))
    fun put_PrefixText(Prefix: CValuesRef<*>?): Int = memScoped { put_PrefixText(Prefix?.getPointer(this)) }
    fun get_SuffixText(Suffix: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_17(ptr, Suffix))
    fun get_SuffixText(Suffix: CValuesRef<*>?): Int = memScoped { get_SuffixText(Suffix?.getPointer(this)) }
    fun put_SuffixText(Suffix: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_18(ptr, Suffix))
    fun put_SuffixText(Suffix: CValuesRef<*>?): Int = memScoped { put_SuffixText(Suffix?.getPointer(this)) }
    fun get_RecognitionFlags(Modes: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_19(ptr, Modes))
    fun get_RecognitionFlags(Modes: CValuesRef<*>?): Int = memScoped { get_RecognitionFlags(Modes?.getPointer(this)) }
    fun put_RecognitionFlags(Modes: Int): Int = checkHresult(abiIInkRecognizerContext_20(ptr, Modes))
    fun get_WordList(WordList: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_21(ptr, WordList))
    fun get_WordList(WordList: CValuesRef<*>?): Int = memScoped { get_WordList(WordList?.getPointer(this)) }
    fun putref_WordList(WordList: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_22(ptr, WordList))
    fun putref_WordList(WordList: CValuesRef<*>?): Int = memScoped { putref_WordList(WordList?.getPointer(this)) }
    fun get_Recognizer(Recognizer: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_23(ptr, Recognizer))
    fun get_Recognizer(Recognizer: CValuesRef<*>?): Int = memScoped { get_Recognizer(Recognizer?.getPointer(this)) }
    fun Recognize(RecognitionStatus: CPointer<*>?, RecognitionResult: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_24(ptr, RecognitionStatus, RecognitionResult))
    fun Recognize(RecognitionStatus: CValuesRef<*>?, RecognitionResult: CValuesRef<*>?): Int = memScoped { Recognize(RecognitionStatus?.getPointer(this), RecognitionResult?.getPointer(this)) }
    fun StopBackgroundRecognition(): Int = checkHresult(abiIInkRecognizerContext_25(ptr))
    fun EndInkInput(): Int = checkHresult(abiIInkRecognizerContext_26(ptr))
    fun BackgroundRecognize(CustomData: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkRecognizerContext_27(ptr, CustomData))
    fun BackgroundRecognizeWithAlternates(CustomData: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkRecognizerContext_28(ptr, CustomData))
    fun Clone(RecoContext: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_29(ptr, RecoContext))
    fun Clone(RecoContext: CValuesRef<*>?): Int = memScoped { Clone(RecoContext?.getPointer(this)) }
    fun IsStringSupported(String: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext_30(ptr, String, Supported))
    fun IsStringSupported(String: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { IsStringSupported(String?.getPointer(this), Supported?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc68f52f9u, 0x32a3u, 0x4625u, 0x906c44fc23b40958uL)
    }
}

interface IInkRecognizerContextImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Strokes(Strokes: COpaquePointer?): Int
    fun putref_Strokes(Strokes: COpaquePointer?): Int
    fun get_CharacterAutoCompletionMode(Mode: COpaquePointer?): Int
    fun put_CharacterAutoCompletionMode(Mode: Int): Int
    fun get_Factoid(Factoid: COpaquePointer?): Int
    fun put_Factoid(factoid: COpaquePointer?): Int
    fun get_Guide(RecognizerGuide: COpaquePointer?): Int
    fun putref_Guide(RecognizerGuide: COpaquePointer?): Int
    fun get_PrefixText(Prefix: COpaquePointer?): Int
    fun put_PrefixText(Prefix: COpaquePointer?): Int
    fun get_SuffixText(Suffix: COpaquePointer?): Int
    fun put_SuffixText(Suffix: COpaquePointer?): Int
    fun get_RecognitionFlags(Modes: COpaquePointer?): Int
    fun put_RecognitionFlags(Modes: Int): Int
    fun get_WordList(WordList: COpaquePointer?): Int
    fun putref_WordList(WordList: COpaquePointer?): Int
    fun get_Recognizer(Recognizer: COpaquePointer?): Int
    fun Recognize(RecognitionStatus: COpaquePointer?, RecognitionResult: COpaquePointer?): Int
    fun StopBackgroundRecognition(): Int
    fun EndInkInput(): Int
    fun Clone(RecoContext: COpaquePointer?): Int
    fun IsStringSupported(String: COpaquePointer?, Supported: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc68f52f9u, 0x32a3u, 0x4625u, 0x906c44fc23b40958uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc68f52f9u, 0x32a3u, 0x4625u, 0x906c44fc23b40958uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).putref_Strokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_CharacterAutoCompletionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRecognizerContextImpl).put_CharacterAutoCompletionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_Factoid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).put_Factoid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_Guide(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).putref_Guide(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_PrefixText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).put_PrefixText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_SuffixText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).put_SuffixText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_RecognitionFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRecognizerContextImpl).put_RecognitionFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_WordList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).putref_WordList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).get_Recognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).Recognize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).StopBackgroundRecognition() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).EndInkInput() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContextImpl).IsStringSupported(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkRecognizerContext2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerContext2_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IInkRecognizerContext2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_EnabledUnicodeRanges(UnicodeRanges: CPointer<*>?): Int = checkHresult(abiIInkRecognizerContext2_7(ptr, UnicodeRanges))
    fun get_EnabledUnicodeRanges(UnicodeRanges: CValuesRef<*>?): Int = memScoped { get_EnabledUnicodeRanges(UnicodeRanges?.getPointer(this)) }
    fun put_EnabledUnicodeRanges(UnicodeRanges: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIInkRecognizerContext2_8(ptr, UnicodeRanges))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6f0e32fu, 0x73d8u, 0x408eu, 0x8e9f5fea592c363fuL)
    }
}

interface IInkRecognizerContext2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_EnabledUnicodeRanges(UnicodeRanges: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6f0e32fu, 0x73d8u, 0x408eu, 0x8e9f5fea592c363fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6f0e32fu, 0x73d8u, 0x408eu, 0x8e9f5fea592c363fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContext2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContext2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContext2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContext2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerContext2Impl).get_EnabledUnicodeRanges(a0) } },
                null,
            ))
        }
    }
}

private fun abiIInkRecognizerGuide_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRecognizerGuide_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRecognizerGuide_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRecognizerGuide_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizerGuide_18(self: COpaquePointer?, a0: CValue<InkRecoGuide>): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<InkRecoGuide>())) }

open class IInkRecognizerGuide(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_WritingBox(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_7(ptr, Rectangle))
    fun get_WritingBox(Rectangle: CValuesRef<*>?): Int = memScoped { get_WritingBox(Rectangle?.getPointer(this)) }
    fun put_WritingBox(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_8(ptr, Rectangle))
    fun put_WritingBox(Rectangle: CValuesRef<*>?): Int = memScoped { put_WritingBox(Rectangle?.getPointer(this)) }
    fun get_DrawnBox(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_9(ptr, Rectangle))
    fun get_DrawnBox(Rectangle: CValuesRef<*>?): Int = memScoped { get_DrawnBox(Rectangle?.getPointer(this)) }
    fun put_DrawnBox(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_10(ptr, Rectangle))
    fun put_DrawnBox(Rectangle: CValuesRef<*>?): Int = memScoped { put_DrawnBox(Rectangle?.getPointer(this)) }
    fun get_Rows(Units: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_11(ptr, Units))
    fun get_Rows(Units: CValuesRef<*>?): Int = memScoped { get_Rows(Units?.getPointer(this)) }
    fun put_Rows(Units: Int): Int = checkHresult(abiIInkRecognizerGuide_12(ptr, Units))
    fun get_Columns(Units: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_13(ptr, Units))
    fun get_Columns(Units: CValuesRef<*>?): Int = memScoped { get_Columns(Units?.getPointer(this)) }
    fun put_Columns(Units: Int): Int = checkHresult(abiIInkRecognizerGuide_14(ptr, Units))
    fun get_Midline(Units: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_15(ptr, Units))
    fun get_Midline(Units: CValuesRef<*>?): Int = memScoped { get_Midline(Units?.getPointer(this)) }
    fun put_Midline(Units: Int): Int = checkHresult(abiIInkRecognizerGuide_16(ptr, Units))
    fun get_GuideData(pRecoGuide: CPointer<*>?): Int = checkHresult(abiIInkRecognizerGuide_17(ptr, pRecoGuide))
    fun get_GuideData(pRecoGuide: CValuesRef<*>?): Int = memScoped { get_GuideData(pRecoGuide?.getPointer(this)) }
    fun put_GuideData(recoGuide: CValue<InkRecoGuide>): Int = checkHresult(abiIInkRecognizerGuide_18(ptr, recoGuide))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd934be07u, 0x7b84u, 0x4208u, 0x913683c20994e905uL)
    }
}

interface IInkRecognizerGuideImpl : windows.win32.system.com.IDispatchImpl {
    fun get_WritingBox(Rectangle: COpaquePointer?): Int
    fun put_WritingBox(Rectangle: COpaquePointer?): Int
    fun get_DrawnBox(Rectangle: COpaquePointer?): Int
    fun put_DrawnBox(Rectangle: COpaquePointer?): Int
    fun get_Rows(Units: COpaquePointer?): Int
    fun put_Rows(Units: Int): Int
    fun get_Columns(Units: COpaquePointer?): Int
    fun put_Columns(Units: Int): Int
    fun get_Midline(Units: COpaquePointer?): Int
    fun put_Midline(Units: Int): Int
    fun get_GuideData(pRecoGuide: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd934be07u, 0x7b84u, 0x4208u, 0x913683c20994e905uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd934be07u, 0x7b84u, 0x4208u, 0x913683c20994e905uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).get_WritingBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).put_WritingBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).get_DrawnBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).put_DrawnBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).get_Rows(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRecognizerGuideImpl).put_Rows(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).get_Columns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRecognizerGuideImpl).put_Columns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).get_Midline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRecognizerGuideImpl).put_Midline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizerGuideImpl).get_GuideData(a0) } },
                null,
            ))
        }
    }
}

private fun abiIInkRecognizers_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizers_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognizers_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkRecognizers_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInkRecognizers(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkRecognizers_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkRecognizers_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun GetDefaultRecognizer(lcid: Int, DefaultRecognizer: CPointer<*>?): Int = checkHresult(abiIInkRecognizers_9(ptr, lcid, DefaultRecognizer))
    fun GetDefaultRecognizer(lcid: Int, DefaultRecognizer: CValuesRef<*>?): Int = memScoped { GetDefaultRecognizer(lcid, DefaultRecognizer?.getPointer(this)) }
    fun Item(Index: Int, InkRecognizer: CPointer<*>?): Int = checkHresult(abiIInkRecognizers_10(ptr, Index, InkRecognizer))
    fun Item(Index: Int, InkRecognizer: CValuesRef<*>?): Int = memScoped { Item(Index, InkRecognizer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ccc4f12u, 0xb0b7u, 0x4a8bu, 0xbf584aeca4e8cefduL)
    }
}

interface IInkRecognizersImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun GetDefaultRecognizer(lcid: Int, DefaultRecognizer: COpaquePointer?): Int
    fun Item(Index: Int, InkRecognizer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ccc4f12u, 0xb0b7u, 0x4a8bu, 0xbf584aeca4e8cefduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ccc4f12u, 0xb0b7u, 0x4a8bu, 0xbf584aeca4e8cefduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).GetDefaultRecognizer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkRecognizersImpl).Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkRectangle_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRectangle_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRectangle_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRectangle_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRectangle_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRectangle_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRectangle_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRectangle_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkRectangle_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRectangle_16(self: COpaquePointer?, a0: CValue<platform.windows.RECT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>())) }

private fun abiIInkRectangle_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIInkRectangle_18(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

open class IInkRectangle(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Top(Units: CPointer<*>?): Int = checkHresult(abiIInkRectangle_7(ptr, Units))
    fun get_Top(Units: CValuesRef<*>?): Int = memScoped { get_Top(Units?.getPointer(this)) }
    fun put_Top(Units: Int): Int = checkHresult(abiIInkRectangle_8(ptr, Units))
    fun get_Left(Units: CPointer<*>?): Int = checkHresult(abiIInkRectangle_9(ptr, Units))
    fun get_Left(Units: CValuesRef<*>?): Int = memScoped { get_Left(Units?.getPointer(this)) }
    fun put_Left(Units: Int): Int = checkHresult(abiIInkRectangle_10(ptr, Units))
    fun get_Bottom(Units: CPointer<*>?): Int = checkHresult(abiIInkRectangle_11(ptr, Units))
    fun get_Bottom(Units: CValuesRef<*>?): Int = memScoped { get_Bottom(Units?.getPointer(this)) }
    fun put_Bottom(Units: Int): Int = checkHresult(abiIInkRectangle_12(ptr, Units))
    fun get_Right(Units: CPointer<*>?): Int = checkHresult(abiIInkRectangle_13(ptr, Units))
    fun get_Right(Units: CValuesRef<*>?): Int = memScoped { get_Right(Units?.getPointer(this)) }
    fun put_Right(Units: Int): Int = checkHresult(abiIInkRectangle_14(ptr, Units))
    fun get_Data(Rect: CPointer<*>?): Int = checkHresult(abiIInkRectangle_15(ptr, Rect))
    fun get_Data(Rect: CValuesRef<*>?): Int = memScoped { get_Data(Rect?.getPointer(this)) }
    fun put_Data(Rect: CValue<platform.windows.RECT>): Int = checkHresult(abiIInkRectangle_16(ptr, Rect))
    fun GetRectangle(Top: CPointer<*>?, Left: CPointer<*>?, Bottom: CPointer<*>?, Right: CPointer<*>?): Int = checkHresult(abiIInkRectangle_17(ptr, Top, Left, Bottom, Right))
    fun GetRectangle(Top: CValuesRef<*>?, Left: CValuesRef<*>?, Bottom: CValuesRef<*>?, Right: CValuesRef<*>?): Int = memScoped { GetRectangle(Top?.getPointer(this), Left?.getPointer(this), Bottom?.getPointer(this), Right?.getPointer(this)) }
    fun SetRectangle(Top: Int, Left: Int, Bottom: Int, Right: Int): Int = checkHresult(abiIInkRectangle_18(ptr, Top, Left, Bottom, Right))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9794ff82u, 0x6071u, 0x4717u, 0x8a8b6ac7c64a686euL)
    }
}

interface IInkRectangleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Top(Units: COpaquePointer?): Int
    fun put_Top(Units: Int): Int
    fun get_Left(Units: COpaquePointer?): Int
    fun put_Left(Units: Int): Int
    fun get_Bottom(Units: COpaquePointer?): Int
    fun put_Bottom(Units: Int): Int
    fun get_Right(Units: COpaquePointer?): Int
    fun put_Right(Units: Int): Int
    fun get_Data(Rect: COpaquePointer?): Int
    fun GetRectangle(Top: COpaquePointer?, Left: COpaquePointer?, Bottom: COpaquePointer?, Right: COpaquePointer?): Int
    fun SetRectangle(Top: Int, Left: Int, Bottom: Int, Right: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9794ff82u, 0x6071u, 0x4717u, 0x8a8b6ac7c64a686euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9794ff82u, 0x6071u, 0x4717u, 0x8a8b6ac7c64a686euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).get_Top(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRectangleImpl).put_Top(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).get_Left(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRectangleImpl).put_Left(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).get_Bottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRectangleImpl).put_Bottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).get_Right(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInkRectangleImpl).put_Right(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).get_Data(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IInkRectangleImpl).GetRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IInkRectangleImpl).SetRectangle(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInkRenderer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRenderer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRenderer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRenderer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRenderer_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkRenderer_12(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIInkRenderer_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIInkRenderer_14(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIInkRenderer_15(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkRenderer_16(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkRenderer_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkRenderer_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIInkRenderer_19(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 19).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkRenderer_20(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIInkRenderer_21(self: COpaquePointer?, a0: Float, a1: Float, a2: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt())

open class IInkRenderer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetViewTransform(ViewTransform: CPointer<*>?): Int = checkHresult(abiIInkRenderer_7(ptr, ViewTransform))
    fun GetViewTransform(ViewTransform: CValuesRef<*>?): Int = memScoped { GetViewTransform(ViewTransform?.getPointer(this)) }
    fun SetViewTransform(ViewTransform: CPointer<*>?): Int = checkHresult(abiIInkRenderer_8(ptr, ViewTransform))
    fun SetViewTransform(ViewTransform: CValuesRef<*>?): Int = memScoped { SetViewTransform(ViewTransform?.getPointer(this)) }
    fun GetObjectTransform(ObjectTransform: CPointer<*>?): Int = checkHresult(abiIInkRenderer_9(ptr, ObjectTransform))
    fun GetObjectTransform(ObjectTransform: CValuesRef<*>?): Int = memScoped { GetObjectTransform(ObjectTransform?.getPointer(this)) }
    fun SetObjectTransform(ObjectTransform: CPointer<*>?): Int = checkHresult(abiIInkRenderer_10(ptr, ObjectTransform))
    fun SetObjectTransform(ObjectTransform: CValuesRef<*>?): Int = memScoped { SetObjectTransform(ObjectTransform?.getPointer(this)) }
    fun Draw(hDC: Long, Strokes: CPointer<*>?): Int = checkHresult(abiIInkRenderer_11(ptr, hDC, Strokes))
    fun Draw(hDC: Long, Strokes: CValuesRef<*>?): Int = memScoped { Draw(hDC, Strokes?.getPointer(this)) }
    fun DrawStroke(hDC: Long, Stroke: CPointer<*>?, DrawingAttributes: CPointer<*>?): Int = checkHresult(abiIInkRenderer_12(ptr, hDC, Stroke, DrawingAttributes))
    fun DrawStroke(hDC: Long, Stroke: CValuesRef<*>?, DrawingAttributes: CValuesRef<*>?): Int = memScoped { DrawStroke(hDC, Stroke?.getPointer(this), DrawingAttributes?.getPointer(this)) }
    fun PixelToInkSpace(hDC: Long, x: CPointer<*>?, y: CPointer<*>?): Int = checkHresult(abiIInkRenderer_13(ptr, hDC, x, y))
    fun PixelToInkSpace(hDC: Long, x: CValuesRef<*>?, y: CValuesRef<*>?): Int = memScoped { PixelToInkSpace(hDC, x?.getPointer(this), y?.getPointer(this)) }
    fun InkSpaceToPixel(hdcDisplay: Long, x: CPointer<*>?, y: CPointer<*>?): Int = checkHresult(abiIInkRenderer_14(ptr, hdcDisplay, x, y))
    fun InkSpaceToPixel(hdcDisplay: Long, x: CValuesRef<*>?, y: CValuesRef<*>?): Int = memScoped { InkSpaceToPixel(hdcDisplay, x?.getPointer(this), y?.getPointer(this)) }
    fun PixelToInkSpaceFromPoints(hDC: Long, Points: CPointer<*>?): Int = checkHresult(abiIInkRenderer_15(ptr, hDC, Points))
    fun PixelToInkSpaceFromPoints(hDC: Long, Points: CValuesRef<*>?): Int = memScoped { PixelToInkSpaceFromPoints(hDC, Points?.getPointer(this)) }
    fun InkSpaceToPixelFromPoints(hDC: Long, Points: CPointer<*>?): Int = checkHresult(abiIInkRenderer_16(ptr, hDC, Points))
    fun InkSpaceToPixelFromPoints(hDC: Long, Points: CValuesRef<*>?): Int = memScoped { InkSpaceToPixelFromPoints(hDC, Points?.getPointer(this)) }
    fun Measure(Strokes: CPointer<*>?, Rectangle: CPointer<*>?): Int = checkHresult(abiIInkRenderer_17(ptr, Strokes, Rectangle))
    fun Measure(Strokes: CValuesRef<*>?, Rectangle: CValuesRef<*>?): Int = memScoped { Measure(Strokes?.getPointer(this), Rectangle?.getPointer(this)) }
    fun MeasureStroke(Stroke: CPointer<*>?, DrawingAttributes: CPointer<*>?, Rectangle: CPointer<*>?): Int = checkHresult(abiIInkRenderer_18(ptr, Stroke, DrawingAttributes, Rectangle))
    fun MeasureStroke(Stroke: CValuesRef<*>?, DrawingAttributes: CValuesRef<*>?, Rectangle: CValuesRef<*>?): Int = memScoped { MeasureStroke(Stroke?.getPointer(this), DrawingAttributes?.getPointer(this), Rectangle?.getPointer(this)) }
    fun Move(HorizontalComponent: Float, VerticalComponent: Float): Int = checkHresult(abiIInkRenderer_19(ptr, HorizontalComponent, VerticalComponent))
    fun Rotate(Degrees: Float, x: Float, y: Float): Int = checkHresult(abiIInkRenderer_20(ptr, Degrees, x, y))
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float, ApplyOnPenWidth: Short): Int = checkHresult(abiIInkRenderer_21(ptr, HorizontalMultiplier, VerticalMultiplier, ApplyOnPenWidth))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6257a9cu, 0xb511u, 0x4f4cu, 0xa8b0a7dbc9506b83uL)
    }
}

interface IInkRendererImpl : windows.win32.system.com.IDispatchImpl {
    fun GetViewTransform(ViewTransform: COpaquePointer?): Int
    fun SetViewTransform(ViewTransform: COpaquePointer?): Int
    fun GetObjectTransform(ObjectTransform: COpaquePointer?): Int
    fun SetObjectTransform(ObjectTransform: COpaquePointer?): Int
    fun Draw(hDC: Long, Strokes: COpaquePointer?): Int
    fun DrawStroke(hDC: Long, Stroke: COpaquePointer?, DrawingAttributes: COpaquePointer?): Int
    fun PixelToInkSpace(hDC: Long, x: COpaquePointer?, y: COpaquePointer?): Int
    fun InkSpaceToPixel(hdcDisplay: Long, x: COpaquePointer?, y: COpaquePointer?): Int
    fun PixelToInkSpaceFromPoints(hDC: Long, Points: COpaquePointer?): Int
    fun InkSpaceToPixelFromPoints(hDC: Long, Points: COpaquePointer?): Int
    fun Measure(Strokes: COpaquePointer?, Rectangle: COpaquePointer?): Int
    fun MeasureStroke(Stroke: COpaquePointer?, DrawingAttributes: COpaquePointer?, Rectangle: COpaquePointer?): Int
    fun Move(HorizontalComponent: Float, VerticalComponent: Float): Int
    fun Rotate(Degrees: Float, x: Float, y: Float): Int
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float, ApplyOnPenWidth: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6257a9cu, 0xb511u, 0x4f4cu, 0xa8b0a7dbc9506b83uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6257a9cu, 0xb511u, 0x4f4cu, 0xa8b0a7dbc9506b83uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).GetViewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).SetViewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).GetObjectTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).SetObjectTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).Draw(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).DrawStroke(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).PixelToInkSpace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).InkSpaceToPixel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).PixelToInkSpaceFromPoints(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).InkSpaceToPixelFromPoints(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).Measure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInkRendererImpl).MeasureStroke(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkRendererImpl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as IInkRendererImpl).Rotate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Short -> implemented(self) { (it as IInkRendererImpl).ScaleTransform(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInkStrokeDisp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkStrokeDisp_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkStrokeDisp_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkStrokeDisp_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_24(self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIInkStrokeDisp_25(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIInkStrokeDisp_26(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkStrokeDisp_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIInkStrokeDisp_28(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInkStrokeDisp_29(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1, a2, address(a3)) }

private fun abiIInkStrokeDisp_30(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInkStrokeDisp_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIInkStrokeDisp_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: Int, a3: Int, a4: CPointer<*>?): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a2, a3, address(a4)) }

private fun abiIInkStrokeDisp_33(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkStrokeDisp_34(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIInkStrokeDisp_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeDisp_36(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 36).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkStrokeDisp_37(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 37).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIInkStrokeDisp_38(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 38).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkStrokeDisp_39(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 39).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

open class IInkStrokeDisp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ID(ID: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_7(ptr, ID))
    fun get_ID(ID: CValuesRef<*>?): Int = memScoped { get_ID(ID?.getPointer(this)) }
    fun get_BezierPoints(Points: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_8(ptr, Points))
    fun get_BezierPoints(Points: CValuesRef<*>?): Int = memScoped { get_BezierPoints(Points?.getPointer(this)) }
    fun get_DrawingAttributes(DrawAttrs: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_9(ptr, DrawAttrs))
    fun get_DrawingAttributes(DrawAttrs: CValuesRef<*>?): Int = memScoped { get_DrawingAttributes(DrawAttrs?.getPointer(this)) }
    fun putref_DrawingAttributes(DrawAttrs: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_10(ptr, DrawAttrs))
    fun putref_DrawingAttributes(DrawAttrs: CValuesRef<*>?): Int = memScoped { putref_DrawingAttributes(DrawAttrs?.getPointer(this)) }
    fun get_Ink(Ink: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_11(ptr, Ink))
    fun get_Ink(Ink: CValuesRef<*>?): Int = memScoped { get_Ink(Ink?.getPointer(this)) }
    fun get_ExtendedProperties(Properties: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_12(ptr, Properties))
    fun get_ExtendedProperties(Properties: CValuesRef<*>?): Int = memScoped { get_ExtendedProperties(Properties?.getPointer(this)) }
    fun get_PolylineCusps(Cusps: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_13(ptr, Cusps))
    fun get_PolylineCusps(Cusps: CValuesRef<*>?): Int = memScoped { get_PolylineCusps(Cusps?.getPointer(this)) }
    fun get_BezierCusps(Cusps: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_14(ptr, Cusps))
    fun get_BezierCusps(Cusps: CValuesRef<*>?): Int = memScoped { get_BezierCusps(Cusps?.getPointer(this)) }
    fun get_SelfIntersections(Intersections: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_15(ptr, Intersections))
    fun get_SelfIntersections(Intersections: CValuesRef<*>?): Int = memScoped { get_SelfIntersections(Intersections?.getPointer(this)) }
    fun get_PacketCount(plCount: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_16(ptr, plCount))
    fun get_PacketCount(plCount: CValuesRef<*>?): Int = memScoped { get_PacketCount(plCount?.getPointer(this)) }
    fun get_PacketSize(plSize: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_17(ptr, plSize))
    fun get_PacketSize(plSize: CValuesRef<*>?): Int = memScoped { get_PacketSize(plSize?.getPointer(this)) }
    fun get_PacketDescription(PacketDescription: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_18(ptr, PacketDescription))
    fun get_PacketDescription(PacketDescription: CValuesRef<*>?): Int = memScoped { get_PacketDescription(PacketDescription?.getPointer(this)) }
    fun get_Deleted(Deleted: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_19(ptr, Deleted))
    fun get_Deleted(Deleted: CValuesRef<*>?): Int = memScoped { get_Deleted(Deleted?.getPointer(this)) }
    fun GetBoundingBox(BoundingBoxMode: Int, Rectangle: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_20(ptr, BoundingBoxMode, Rectangle))
    fun GetBoundingBox(BoundingBoxMode: Int, Rectangle: CValuesRef<*>?): Int = memScoped { GetBoundingBox(BoundingBoxMode, Rectangle?.getPointer(this)) }
    fun FindIntersections(Strokes: CPointer<*>?, Intersections: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_21(ptr, Strokes, Intersections))
    fun FindIntersections(Strokes: CValuesRef<*>?, Intersections: CValuesRef<*>?): Int = memScoped { FindIntersections(Strokes?.getPointer(this), Intersections?.getPointer(this)) }
    fun GetRectangleIntersections(Rectangle: CPointer<*>?, Intersections: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_22(ptr, Rectangle, Intersections))
    fun GetRectangleIntersections(Rectangle: CValuesRef<*>?, Intersections: CValuesRef<*>?): Int = memScoped { GetRectangleIntersections(Rectangle?.getPointer(this), Intersections?.getPointer(this)) }
    fun Clip(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_23(ptr, Rectangle))
    fun Clip(Rectangle: CValuesRef<*>?): Int = memScoped { Clip(Rectangle?.getPointer(this)) }
    fun HitTestCircle(X: Int, Y: Int, Radius: Float, Intersects: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_24(ptr, X, Y, Radius, Intersects))
    fun HitTestCircle(X: Int, Y: Int, Radius: Float, Intersects: CValuesRef<*>?): Int = memScoped { HitTestCircle(X, Y, Radius, Intersects?.getPointer(this)) }
    fun NearestPoint(X: Int, Y: Int, Distance: CPointer<*>?, Point: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_25(ptr, X, Y, Distance, Point))
    fun NearestPoint(X: Int, Y: Int, Distance: CValuesRef<*>?, Point: CValuesRef<*>?): Int = memScoped { NearestPoint(X, Y, Distance?.getPointer(this), Point?.getPointer(this)) }
    fun Split(SplitAt: Float, NewStroke: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_26(ptr, SplitAt, NewStroke))
    fun Split(SplitAt: Float, NewStroke: CValuesRef<*>?): Int = memScoped { Split(SplitAt, NewStroke?.getPointer(this)) }
    fun GetPacketDescriptionPropertyMetrics(PropertyName: CPointer<*>?, Minimum: CPointer<*>?, Maximum: CPointer<*>?, Units: CPointer<*>?, Resolution: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_27(ptr, PropertyName, Minimum, Maximum, Units, Resolution))
    fun GetPacketDescriptionPropertyMetrics(PropertyName: CValuesRef<*>?, Minimum: CValuesRef<*>?, Maximum: CValuesRef<*>?, Units: CValuesRef<*>?, Resolution: CValuesRef<*>?): Int = memScoped { GetPacketDescriptionPropertyMetrics(PropertyName?.getPointer(this), Minimum?.getPointer(this), Maximum?.getPointer(this), Units?.getPointer(this), Resolution?.getPointer(this)) }
    fun GetPoints(Index: Int, Count: Int, Points: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_28(ptr, Index, Count, Points))
    fun GetPoints(Index: Int, Count: Int, Points: CValuesRef<*>?): Int = memScoped { GetPoints(Index, Count, Points?.getPointer(this)) }
    fun SetPoints(Points: CValue<windows.win32.system.variant.VARIANT>, Index: Int, Count: Int, NumberOfPointsSet: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_29(ptr, Points, Index, Count, NumberOfPointsSet))
    fun SetPoints(Points: CValue<windows.win32.system.variant.VARIANT>, Index: Int, Count: Int, NumberOfPointsSet: CValuesRef<*>?): Int = memScoped { SetPoints(Points, Index, Count, NumberOfPointsSet?.getPointer(this)) }
    fun GetPacketData(Index: Int, Count: Int, PacketData: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_30(ptr, Index, Count, PacketData))
    fun GetPacketData(Index: Int, Count: Int, PacketData: CValuesRef<*>?): Int = memScoped { GetPacketData(Index, Count, PacketData?.getPointer(this)) }
    fun GetPacketValuesByProperty(PropertyName: CPointer<*>?, Index: Int, Count: Int, PacketValues: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_31(ptr, PropertyName, Index, Count, PacketValues))
    fun GetPacketValuesByProperty(PropertyName: CValuesRef<*>?, Index: Int, Count: Int, PacketValues: CValuesRef<*>?): Int = memScoped { GetPacketValuesByProperty(PropertyName?.getPointer(this), Index, Count, PacketValues?.getPointer(this)) }
    fun SetPacketValuesByProperty(bstrPropertyName: CPointer<*>?, PacketValues: CValue<windows.win32.system.variant.VARIANT>, Index: Int, Count: Int, NumberOfPacketsSet: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_32(ptr, bstrPropertyName, PacketValues, Index, Count, NumberOfPacketsSet))
    fun SetPacketValuesByProperty(bstrPropertyName: CValuesRef<*>?, PacketValues: CValue<windows.win32.system.variant.VARIANT>, Index: Int, Count: Int, NumberOfPacketsSet: CValuesRef<*>?): Int = memScoped { SetPacketValuesByProperty(bstrPropertyName?.getPointer(this), PacketValues, Index, Count, NumberOfPacketsSet?.getPointer(this)) }
    fun GetFlattenedBezierPoints(FittingError: Int, FlattenedBezierPoints: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_33(ptr, FittingError, FlattenedBezierPoints))
    fun GetFlattenedBezierPoints(FittingError: Int, FlattenedBezierPoints: CValuesRef<*>?): Int = memScoped { GetFlattenedBezierPoints(FittingError, FlattenedBezierPoints?.getPointer(this)) }
    fun Transform(Transform: CPointer<*>?, ApplyOnPenWidth: Short): Int = checkHresult(abiIInkStrokeDisp_34(ptr, Transform, ApplyOnPenWidth))
    fun Transform(Transform: CValuesRef<*>?, ApplyOnPenWidth: Short): Int = memScoped { Transform(Transform?.getPointer(this), ApplyOnPenWidth) }
    fun ScaleToRectangle(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkStrokeDisp_35(ptr, Rectangle))
    fun ScaleToRectangle(Rectangle: CValuesRef<*>?): Int = memScoped { ScaleToRectangle(Rectangle?.getPointer(this)) }
    fun Move(HorizontalComponent: Float, VerticalComponent: Float): Int = checkHresult(abiIInkStrokeDisp_36(ptr, HorizontalComponent, VerticalComponent))
    fun Rotate(Degrees: Float, x: Float, y: Float): Int = checkHresult(abiIInkStrokeDisp_37(ptr, Degrees, x, y))
    fun Shear(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int = checkHresult(abiIInkStrokeDisp_38(ptr, HorizontalMultiplier, VerticalMultiplier))
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int = checkHresult(abiIInkStrokeDisp_39(ptr, HorizontalMultiplier, VerticalMultiplier))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43242feau, 0x91d1u, 0x4a72u, 0x963efbb91829cfa2uL)
    }
}

interface IInkStrokeDispImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ID(ID: COpaquePointer?): Int
    fun get_BezierPoints(Points: COpaquePointer?): Int
    fun get_DrawingAttributes(DrawAttrs: COpaquePointer?): Int
    fun putref_DrawingAttributes(DrawAttrs: COpaquePointer?): Int
    fun get_Ink(Ink: COpaquePointer?): Int
    fun get_ExtendedProperties(Properties: COpaquePointer?): Int
    fun get_PolylineCusps(Cusps: COpaquePointer?): Int
    fun get_BezierCusps(Cusps: COpaquePointer?): Int
    fun get_SelfIntersections(Intersections: COpaquePointer?): Int
    fun get_PacketCount(plCount: COpaquePointer?): Int
    fun get_PacketSize(plSize: COpaquePointer?): Int
    fun get_PacketDescription(PacketDescription: COpaquePointer?): Int
    fun get_Deleted(Deleted: COpaquePointer?): Int
    fun GetBoundingBox(BoundingBoxMode: Int, Rectangle: COpaquePointer?): Int
    fun FindIntersections(Strokes: COpaquePointer?, Intersections: COpaquePointer?): Int
    fun GetRectangleIntersections(Rectangle: COpaquePointer?, Intersections: COpaquePointer?): Int
    fun Clip(Rectangle: COpaquePointer?): Int
    fun HitTestCircle(X: Int, Y: Int, Radius: Float, Intersects: COpaquePointer?): Int
    fun NearestPoint(X: Int, Y: Int, Distance: COpaquePointer?, Point: COpaquePointer?): Int
    fun Split(SplitAt: Float, NewStroke: COpaquePointer?): Int
    fun GetPacketDescriptionPropertyMetrics(PropertyName: COpaquePointer?, Minimum: COpaquePointer?, Maximum: COpaquePointer?, Units: COpaquePointer?, Resolution: COpaquePointer?): Int
    fun GetPoints(Index: Int, Count: Int, Points: COpaquePointer?): Int
    fun GetPacketData(Index: Int, Count: Int, PacketData: COpaquePointer?): Int
    fun GetPacketValuesByProperty(PropertyName: COpaquePointer?, Index: Int, Count: Int, PacketValues: COpaquePointer?): Int
    fun GetFlattenedBezierPoints(FittingError: Int, FlattenedBezierPoints: COpaquePointer?): Int
    fun Transform(Transform: COpaquePointer?, ApplyOnPenWidth: Short): Int
    fun ScaleToRectangle(Rectangle: COpaquePointer?): Int
    fun Move(HorizontalComponent: Float, VerticalComponent: Float): Int
    fun Rotate(Degrees: Float, x: Float, y: Float): Int
    fun Shear(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43242feau, 0x91d1u, 0x4a72u, 0x963efbb91829cfa2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43242feau, 0x91d1u, 0x4a72u, 0x963efbb91829cfa2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_ID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_BezierPoints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).putref_DrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_ExtendedProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_PolylineCusps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_BezierCusps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_SelfIntersections(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_PacketCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_PacketSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_PacketDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).get_Deleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetBoundingBox(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).FindIntersections(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetRectangleIntersections(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).Clip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).HitTestCircle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).NearestPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).Split(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetPacketDescriptionPropertyMetrics(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetPoints(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetPacketData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetPacketValuesByProperty(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).GetFlattenedBezierPoints(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IInkStrokeDispImpl).Transform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokeDispImpl).ScaleToRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkStrokeDispImpl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as IInkStrokeDispImpl).Rotate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkStrokeDispImpl).Shear(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkStrokeDispImpl).ScaleTransform(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkStrokes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkStrokes_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkStrokes_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIInkStrokes_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_21(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 21).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkStrokes_22(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 22).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIInkStrokes_23(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkStrokes_24(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 24).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkStrokes_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokes_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInkStrokes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkStrokes_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkStrokes_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun get_Ink(Ink: CPointer<*>?): Int = checkHresult(abiIInkStrokes_9(ptr, Ink))
    fun get_Ink(Ink: CValuesRef<*>?): Int = memScoped { get_Ink(Ink?.getPointer(this)) }
    fun get_RecognitionResult(RecognitionResult: CPointer<*>?): Int = checkHresult(abiIInkStrokes_10(ptr, RecognitionResult))
    fun get_RecognitionResult(RecognitionResult: CValuesRef<*>?): Int = memScoped { get_RecognitionResult(RecognitionResult?.getPointer(this)) }
    fun ToString(ToString: CPointer<*>?): Int = checkHresult(abiIInkStrokes_11(ptr, ToString))
    fun ToString(ToString: CValuesRef<*>?): Int = memScoped { ToString(ToString?.getPointer(this)) }
    fun Item(Index: Int, Stroke: CPointer<*>?): Int = checkHresult(abiIInkStrokes_12(ptr, Index, Stroke))
    fun Item(Index: Int, Stroke: CValuesRef<*>?): Int = memScoped { Item(Index, Stroke?.getPointer(this)) }
    fun Add(InkStroke: CPointer<*>?): Int = checkHresult(abiIInkStrokes_13(ptr, InkStroke))
    fun Add(InkStroke: CValuesRef<*>?): Int = memScoped { Add(InkStroke?.getPointer(this)) }
    fun AddStrokes(InkStrokes: CPointer<*>?): Int = checkHresult(abiIInkStrokes_14(ptr, InkStrokes))
    fun AddStrokes(InkStrokes: CValuesRef<*>?): Int = memScoped { AddStrokes(InkStrokes?.getPointer(this)) }
    fun Remove(InkStroke: CPointer<*>?): Int = checkHresult(abiIInkStrokes_15(ptr, InkStroke))
    fun Remove(InkStroke: CValuesRef<*>?): Int = memScoped { Remove(InkStroke?.getPointer(this)) }
    fun RemoveStrokes(InkStrokes: CPointer<*>?): Int = checkHresult(abiIInkStrokes_16(ptr, InkStrokes))
    fun RemoveStrokes(InkStrokes: CValuesRef<*>?): Int = memScoped { RemoveStrokes(InkStrokes?.getPointer(this)) }
    fun ModifyDrawingAttributes(DrawAttrs: CPointer<*>?): Int = checkHresult(abiIInkStrokes_17(ptr, DrawAttrs))
    fun ModifyDrawingAttributes(DrawAttrs: CValuesRef<*>?): Int = memScoped { ModifyDrawingAttributes(DrawAttrs?.getPointer(this)) }
    fun GetBoundingBox(BoundingBoxMode: Int, BoundingBox: CPointer<*>?): Int = checkHresult(abiIInkStrokes_18(ptr, BoundingBoxMode, BoundingBox))
    fun GetBoundingBox(BoundingBoxMode: Int, BoundingBox: CValuesRef<*>?): Int = memScoped { GetBoundingBox(BoundingBoxMode, BoundingBox?.getPointer(this)) }
    fun Transform(Transform: CPointer<*>?, ApplyOnPenWidth: Short): Int = checkHresult(abiIInkStrokes_19(ptr, Transform, ApplyOnPenWidth))
    fun Transform(Transform: CValuesRef<*>?, ApplyOnPenWidth: Short): Int = memScoped { Transform(Transform?.getPointer(this), ApplyOnPenWidth) }
    fun ScaleToRectangle(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkStrokes_20(ptr, Rectangle))
    fun ScaleToRectangle(Rectangle: CValuesRef<*>?): Int = memScoped { ScaleToRectangle(Rectangle?.getPointer(this)) }
    fun Move(HorizontalComponent: Float, VerticalComponent: Float): Int = checkHresult(abiIInkStrokes_21(ptr, HorizontalComponent, VerticalComponent))
    fun Rotate(Degrees: Float, x: Float, y: Float): Int = checkHresult(abiIInkStrokes_22(ptr, Degrees, x, y))
    fun Shear(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int = checkHresult(abiIInkStrokes_23(ptr, HorizontalMultiplier, VerticalMultiplier))
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int = checkHresult(abiIInkStrokes_24(ptr, HorizontalMultiplier, VerticalMultiplier))
    fun Clip(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkStrokes_25(ptr, Rectangle))
    fun Clip(Rectangle: CValuesRef<*>?): Int = memScoped { Clip(Rectangle?.getPointer(this)) }
    fun RemoveRecognitionResult(): Int = checkHresult(abiIInkStrokes_26(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1f4c9d8u, 0x590au, 0x4963u, 0xb3ae1935671bb6f3uL)
    }
}

interface IInkStrokesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun get_Ink(Ink: COpaquePointer?): Int
    fun get_RecognitionResult(RecognitionResult: COpaquePointer?): Int
    fun ToString(ToString: COpaquePointer?): Int
    fun Item(Index: Int, Stroke: COpaquePointer?): Int
    fun Add(InkStroke: COpaquePointer?): Int
    fun AddStrokes(InkStrokes: COpaquePointer?): Int
    fun Remove(InkStroke: COpaquePointer?): Int
    fun RemoveStrokes(InkStrokes: COpaquePointer?): Int
    fun ModifyDrawingAttributes(DrawAttrs: COpaquePointer?): Int
    fun GetBoundingBox(BoundingBoxMode: Int, BoundingBox: COpaquePointer?): Int
    fun Transform(Transform: COpaquePointer?, ApplyOnPenWidth: Short): Int
    fun ScaleToRectangle(Rectangle: COpaquePointer?): Int
    fun Move(HorizontalComponent: Float, VerticalComponent: Float): Int
    fun Rotate(Degrees: Float, x: Float, y: Float): Int
    fun Shear(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int
    fun Clip(Rectangle: COpaquePointer?): Int
    fun RemoveRecognitionResult(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1f4c9d8u, 0x590au, 0x4963u, 0xb3ae1935671bb6f3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1f4c9d8u, 0x590au, 0x4963u, 0xb3ae1935671bb6f3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).get_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).get_RecognitionResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).ToString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).AddStrokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).RemoveStrokes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).ModifyDrawingAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).GetBoundingBox(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IInkStrokesImpl).Transform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).ScaleToRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkStrokesImpl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as IInkStrokesImpl).Rotate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkStrokesImpl).Shear(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkStrokesImpl).ScaleTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).Clip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkStrokesImpl).RemoveRecognitionResult() } },
            ))
        }
    }
}

private fun abiIInkTablet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablet_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablet_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablet_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkTablet_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IInkTablet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiIInkTablet_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_PlugAndPlayId(Id: CPointer<*>?): Int = checkHresult(abiIInkTablet_8(ptr, Id))
    fun get_PlugAndPlayId(Id: CValuesRef<*>?): Int = memScoped { get_PlugAndPlayId(Id?.getPointer(this)) }
    fun get_MaximumInputRectangle(Rectangle: CPointer<*>?): Int = checkHresult(abiIInkTablet_9(ptr, Rectangle))
    fun get_MaximumInputRectangle(Rectangle: CValuesRef<*>?): Int = memScoped { get_MaximumInputRectangle(Rectangle?.getPointer(this)) }
    fun get_HardwareCapabilities(Capabilities: CPointer<*>?): Int = checkHresult(abiIInkTablet_10(ptr, Capabilities))
    fun get_HardwareCapabilities(Capabilities: CValuesRef<*>?): Int = memScoped { get_HardwareCapabilities(Capabilities?.getPointer(this)) }
    fun IsPacketPropertySupported(packetPropertyName: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiIInkTablet_11(ptr, packetPropertyName, Supported))
    fun IsPacketPropertySupported(packetPropertyName: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { IsPacketPropertySupported(packetPropertyName?.getPointer(this), Supported?.getPointer(this)) }
    fun GetPropertyMetrics(propertyName: CPointer<*>?, Minimum: CPointer<*>?, Maximum: CPointer<*>?, Units: CPointer<*>?, Resolution: CPointer<*>?): Int = checkHresult(abiIInkTablet_12(ptr, propertyName, Minimum, Maximum, Units, Resolution))
    fun GetPropertyMetrics(propertyName: CValuesRef<*>?, Minimum: CValuesRef<*>?, Maximum: CValuesRef<*>?, Units: CValuesRef<*>?, Resolution: CValuesRef<*>?): Int = memScoped { GetPropertyMetrics(propertyName?.getPointer(this), Minimum?.getPointer(this), Maximum?.getPointer(this), Units?.getPointer(this), Resolution?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2de25eaau, 0x6ef8u, 0x42d5u, 0xaee9185bc81b912duL)
    }
}

interface IInkTabletImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_PlugAndPlayId(Id: COpaquePointer?): Int
    fun get_MaximumInputRectangle(Rectangle: COpaquePointer?): Int
    fun get_HardwareCapabilities(Capabilities: COpaquePointer?): Int
    fun IsPacketPropertySupported(packetPropertyName: COpaquePointer?, Supported: COpaquePointer?): Int
    fun GetPropertyMetrics(propertyName: COpaquePointer?, Minimum: COpaquePointer?, Maximum: COpaquePointer?, Units: COpaquePointer?, Resolution: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2de25eaau, 0x6ef8u, 0x42d5u, 0xaee9185bc81b912duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2de25eaau, 0x6ef8u, 0x42d5u, 0xaee9185bc81b912duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).get_PlugAndPlayId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).get_MaximumInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).get_HardwareCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).IsPacketPropertySupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IInkTabletImpl).GetPropertyMetrics(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIInkTablet2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkTablet2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DeviceKind(Kind: CPointer<*>?): Int = checkHresult(abiIInkTablet2_7(ptr, Kind))
    fun get_DeviceKind(Kind: CValuesRef<*>?): Int = memScoped { get_DeviceKind(Kind?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90c91ad2u, 0xfa36u, 0x49d6u, 0x9516ce8d570f6f85uL)
    }
}

interface IInkTablet2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_DeviceKind(Kind: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90c91ad2u, 0xfa36u, 0x49d6u, 0x9516ce8d570f6f85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90c91ad2u, 0xfa36u, 0x49d6u, 0x9516ce8d570f6f85uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTablet2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkTablet2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkTablet2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkTablet2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTablet2Impl).get_DeviceKind(a0) } },
            ))
        }
    }
}

private fun abiIInkTablet3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablet3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkTablet3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IsMultiTouch(pIsMultiTouch: CPointer<*>?): Int = checkHresult(abiIInkTablet3_7(ptr, pIsMultiTouch))
    fun get_IsMultiTouch(pIsMultiTouch: CValuesRef<*>?): Int = memScoped { get_IsMultiTouch(pIsMultiTouch?.getPointer(this)) }
    fun get_MaximumCursors(pMaximumCursors: CPointer<*>?): Int = checkHresult(abiIInkTablet3_8(ptr, pMaximumCursors))
    fun get_MaximumCursors(pMaximumCursors: CValuesRef<*>?): Int = memScoped { get_MaximumCursors(pMaximumCursors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e313997u, 0x1327u, 0x41ddu, 0x8ca979f24be17250uL)
    }
}

interface IInkTablet3Impl : windows.win32.system.com.IDispatchImpl {
    fun get_IsMultiTouch(pIsMultiTouch: COpaquePointer?): Int
    fun get_MaximumCursors(pMaximumCursors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e313997u, 0x1327u, 0x41ddu, 0x8ca979f24be17250uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e313997u, 0x1327u, 0x41ddu, 0x8ca979f24be17250uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTablet3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkTablet3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkTablet3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkTablet3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTablet3Impl).get_IsMultiTouch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTablet3Impl).get_MaximumCursors(a0) } },
            ))
        }
    }
}

private fun abiIInkTablets_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablets_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablets_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTablets_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkTablets_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInkTablets(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIInkTablets_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(_NewEnum: CPointer<*>?): Int = checkHresult(abiIInkTablets_8(ptr, _NewEnum))
    fun get__NewEnum(_NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(_NewEnum?.getPointer(this)) }
    fun get_DefaultTablet(DefaultTablet: CPointer<*>?): Int = checkHresult(abiIInkTablets_9(ptr, DefaultTablet))
    fun get_DefaultTablet(DefaultTablet: CValuesRef<*>?): Int = memScoped { get_DefaultTablet(DefaultTablet?.getPointer(this)) }
    fun Item(Index: Int, Tablet: CPointer<*>?): Int = checkHresult(abiIInkTablets_10(ptr, Index, Tablet))
    fun Item(Index: Int, Tablet: CValuesRef<*>?): Int = memScoped { Item(Index, Tablet?.getPointer(this)) }
    fun IsPacketPropertySupported(packetPropertyName: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiIInkTablets_11(ptr, packetPropertyName, Supported))
    fun IsPacketPropertySupported(packetPropertyName: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { IsPacketPropertySupported(packetPropertyName?.getPointer(this), Supported?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112086d9u, 0x7779u, 0x4535u, 0xa699862b43ac1863uL)
    }
}

interface IInkTabletsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(_NewEnum: COpaquePointer?): Int
    fun get_DefaultTablet(DefaultTablet: COpaquePointer?): Int
    fun Item(Index: Int, Tablet: COpaquePointer?): Int
    fun IsPacketPropertySupported(packetPropertyName: COpaquePointer?, Supported: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112086d9u, 0x7779u, 0x4535u, 0xa699862b43ac1863uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x112086d9u, 0x7779u, 0x4535u, 0xa699862b43ac1863uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).get_DefaultTablet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInkTabletsImpl).IsPacketPropertySupported(a0, a1) } },
            ))
        }
    }
}

private fun abiIInkTransform_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkTransform_8(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkTransform_9(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIInkTransform_10(self: COpaquePointer?, a0: Short, a1: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIInkTransform_11(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkTransform_12(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInkTransform_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIInkTransform_14(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5)

private fun abiIInkTransform_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_16(self: COpaquePointer?, a0: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkTransform_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_18(self: COpaquePointer?, a0: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkTransform_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_20(self: COpaquePointer?, a0: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkTransform_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_22(self: COpaquePointer?, a0: Float): Int = method(self, 22).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkTransform_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_24(self: COpaquePointer?, a0: Float): Int = method(self, 24).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkTransform_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_26(self: COpaquePointer?, a0: Float): Int = method(self, 26).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkTransform_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkTransform_28(self: COpaquePointer?, a0: CValue<windows.win32.graphics.gdi.XFORM>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.gdi.XFORM>())) }

open class IInkTransform(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Reset(): Int = checkHresult(abiIInkTransform_7(ptr))
    fun Translate(HorizontalComponent: Float, VerticalComponent: Float): Int = checkHresult(abiIInkTransform_8(ptr, HorizontalComponent, VerticalComponent))
    fun Rotate(Degrees: Float, x: Float, y: Float): Int = checkHresult(abiIInkTransform_9(ptr, Degrees, x, y))
    fun Reflect(Horizontally: Short, Vertically: Short): Int = checkHresult(abiIInkTransform_10(ptr, Horizontally, Vertically))
    fun Shear(HorizontalComponent: Float, VerticalComponent: Float): Int = checkHresult(abiIInkTransform_11(ptr, HorizontalComponent, VerticalComponent))
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int = checkHresult(abiIInkTransform_12(ptr, HorizontalMultiplier, VerticalMultiplier))
    fun GetTransform(eM11: CPointer<*>?, eM12: CPointer<*>?, eM21: CPointer<*>?, eM22: CPointer<*>?, eDx: CPointer<*>?, eDy: CPointer<*>?): Int = checkHresult(abiIInkTransform_13(ptr, eM11, eM12, eM21, eM22, eDx, eDy))
    fun GetTransform(eM11: CValuesRef<*>?, eM12: CValuesRef<*>?, eM21: CValuesRef<*>?, eM22: CValuesRef<*>?, eDx: CValuesRef<*>?, eDy: CValuesRef<*>?): Int = memScoped { GetTransform(eM11?.getPointer(this), eM12?.getPointer(this), eM21?.getPointer(this), eM22?.getPointer(this), eDx?.getPointer(this), eDy?.getPointer(this)) }
    fun SetTransform(eM11: Float, eM12: Float, eM21: Float, eM22: Float, eDx: Float, eDy: Float): Int = checkHresult(abiIInkTransform_14(ptr, eM11, eM12, eM21, eM22, eDx, eDy))
    fun get_eM11(Value: CPointer<*>?): Int = checkHresult(abiIInkTransform_15(ptr, Value))
    fun get_eM11(Value: CValuesRef<*>?): Int = memScoped { get_eM11(Value?.getPointer(this)) }
    fun put_eM11(Value: Float): Int = checkHresult(abiIInkTransform_16(ptr, Value))
    fun get_eM12(Value: CPointer<*>?): Int = checkHresult(abiIInkTransform_17(ptr, Value))
    fun get_eM12(Value: CValuesRef<*>?): Int = memScoped { get_eM12(Value?.getPointer(this)) }
    fun put_eM12(Value: Float): Int = checkHresult(abiIInkTransform_18(ptr, Value))
    fun get_eM21(Value: CPointer<*>?): Int = checkHresult(abiIInkTransform_19(ptr, Value))
    fun get_eM21(Value: CValuesRef<*>?): Int = memScoped { get_eM21(Value?.getPointer(this)) }
    fun put_eM21(Value: Float): Int = checkHresult(abiIInkTransform_20(ptr, Value))
    fun get_eM22(Value: CPointer<*>?): Int = checkHresult(abiIInkTransform_21(ptr, Value))
    fun get_eM22(Value: CValuesRef<*>?): Int = memScoped { get_eM22(Value?.getPointer(this)) }
    fun put_eM22(Value: Float): Int = checkHresult(abiIInkTransform_22(ptr, Value))
    fun get_eDx(Value: CPointer<*>?): Int = checkHresult(abiIInkTransform_23(ptr, Value))
    fun get_eDx(Value: CValuesRef<*>?): Int = memScoped { get_eDx(Value?.getPointer(this)) }
    fun put_eDx(Value: Float): Int = checkHresult(abiIInkTransform_24(ptr, Value))
    fun get_eDy(Value: CPointer<*>?): Int = checkHresult(abiIInkTransform_25(ptr, Value))
    fun get_eDy(Value: CValuesRef<*>?): Int = memScoped { get_eDy(Value?.getPointer(this)) }
    fun put_eDy(Value: Float): Int = checkHresult(abiIInkTransform_26(ptr, Value))
    fun get_Data(XForm: CPointer<*>?): Int = checkHresult(abiIInkTransform_27(ptr, XForm))
    fun get_Data(XForm: CValuesRef<*>?): Int = memScoped { get_Data(XForm?.getPointer(this)) }
    fun put_Data(XForm: CValue<windows.win32.graphics.gdi.XFORM>): Int = checkHresult(abiIInkTransform_28(ptr, XForm))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615f1d43u, 0x8703u, 0x4565u, 0x88e28201d2ecd7b7uL)
    }
}

interface IInkTransformImpl : windows.win32.system.com.IDispatchImpl {
    fun Reset(): Int
    fun Translate(HorizontalComponent: Float, VerticalComponent: Float): Int
    fun Rotate(Degrees: Float, x: Float, y: Float): Int
    fun Reflect(Horizontally: Short, Vertically: Short): Int
    fun Shear(HorizontalComponent: Float, VerticalComponent: Float): Int
    fun ScaleTransform(HorizontalMultiplier: Float, VerticalMultiplier: Float): Int
    fun GetTransform(eM11: COpaquePointer?, eM12: COpaquePointer?, eM21: COpaquePointer?, eM22: COpaquePointer?, eDx: COpaquePointer?, eDy: COpaquePointer?): Int
    fun SetTransform(eM11: Float, eM12: Float, eM21: Float, eM22: Float, eDx: Float, eDy: Float): Int
    fun get_eM11(Value: COpaquePointer?): Int
    fun put_eM11(Value: Float): Int
    fun get_eM12(Value: COpaquePointer?): Int
    fun put_eM12(Value: Float): Int
    fun get_eM21(Value: COpaquePointer?): Int
    fun put_eM21(Value: Float): Int
    fun get_eM22(Value: COpaquePointer?): Int
    fun put_eM22(Value: Float): Int
    fun get_eDx(Value: COpaquePointer?): Int
    fun put_eDx(Value: Float): Int
    fun get_eDy(Value: COpaquePointer?): Int
    fun put_eDy(Value: Float): Int
    fun get_Data(XForm: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615f1d43u, 0x8703u, 0x4565u, 0x88e28201d2ecd7b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x615f1d43u, 0x8703u, 0x4565u, 0x88e28201d2ecd7b7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkTransformImpl).Translate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as IInkTransformImpl).Rotate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short -> implemented(self) { (it as IInkTransformImpl).Reflect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkTransformImpl).Shear(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IInkTransformImpl).ScaleTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).GetTransform(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float -> implemented(self) { (it as IInkTransformImpl).SetTransform(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_eM11(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkTransformImpl).put_eM11(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_eM12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkTransformImpl).put_eM12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_eM21(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkTransformImpl).put_eM21(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_eM22(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkTransformImpl).put_eM22(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_eDx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkTransformImpl).put_eDx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_eDy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInkTransformImpl).put_eDy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkTransformImpl).get_Data(a0) } },
                null,
            ))
        }
    }
}

private fun abiIInkWordList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkWordList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkWordList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkWordList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AddWord(NewWord: CPointer<*>?): Int = checkHresult(abiIInkWordList_7(ptr, NewWord))
    fun AddWord(NewWord: CValuesRef<*>?): Int = memScoped { AddWord(NewWord?.getPointer(this)) }
    fun RemoveWord(RemoveWord: CPointer<*>?): Int = checkHresult(abiIInkWordList_8(ptr, RemoveWord))
    fun RemoveWord(RemoveWord: CValuesRef<*>?): Int = memScoped { RemoveWord(RemoveWord?.getPointer(this)) }
    fun Merge(MergeWordList: CPointer<*>?): Int = checkHresult(abiIInkWordList_9(ptr, MergeWordList))
    fun Merge(MergeWordList: CValuesRef<*>?): Int = memScoped { Merge(MergeWordList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76ba3491u, 0xcb2fu, 0x406bu, 0x99610e0c4cdaaef2uL)
    }
}

interface IInkWordListImpl : windows.win32.system.com.IDispatchImpl {
    fun AddWord(NewWord: COpaquePointer?): Int
    fun RemoveWord(RemoveWord: COpaquePointer?): Int
    fun Merge(MergeWordList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76ba3491u, 0xcb2fu, 0x406bu, 0x99610e0c4cdaaef2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76ba3491u, 0xcb2fu, 0x406bu, 0x99610e0c4cdaaef2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).AddWord(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).RemoveWord(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkWordListImpl).Merge(a0) } },
            ))
        }
    }
}

private fun abiIInkWordList2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInkWordList2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AddWords(NewWords: CPointer<*>?): Int = checkHresult(abiIInkWordList2_7(ptr, NewWords))
    fun AddWords(NewWords: CValuesRef<*>?): Int = memScoped { AddWords(NewWords?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14542586u, 0x11bfu, 0x4f5fu, 0xb6e749d0744aab6euL)
    }
}

interface IInkWordList2Impl : windows.win32.system.com.IDispatchImpl {
    fun AddWords(NewWords: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14542586u, 0x11bfu, 0x4f5fu, 0xb6e749d0744aab6euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14542586u, 0x11bfu, 0x4f5fu, 0xb6e749d0744aab6euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkWordList2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInkWordList2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInkWordList2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInkWordList2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInkWordList2Impl).AddWords(a0) } },
            ))
        }
    }
}

private fun abiIInputPanelWindowHandle_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPanelWindowHandle_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInputPanelWindowHandle_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputPanelWindowHandle_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

open class IInputPanelWindowHandle(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AttachedEditWindow32(AttachedEditWindow: CPointer<*>?): Int = checkHresult(abiIInputPanelWindowHandle_3(ptr, AttachedEditWindow))
    fun get_AttachedEditWindow32(AttachedEditWindow: CValuesRef<*>?): Int = memScoped { get_AttachedEditWindow32(AttachedEditWindow?.getPointer(this)) }
    fun put_AttachedEditWindow32(AttachedEditWindow: Int): Int = checkHresult(abiIInputPanelWindowHandle_4(ptr, AttachedEditWindow))
    fun get_AttachedEditWindow64(AttachedEditWindow: CPointer<*>?): Int = checkHresult(abiIInputPanelWindowHandle_5(ptr, AttachedEditWindow))
    fun get_AttachedEditWindow64(AttachedEditWindow: CValuesRef<*>?): Int = memScoped { get_AttachedEditWindow64(AttachedEditWindow?.getPointer(this)) }
    fun put_AttachedEditWindow64(AttachedEditWindow: Long): Int = checkHresult(abiIInputPanelWindowHandle_6(ptr, AttachedEditWindow))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4af81847u, 0xfdc4u, 0x4fc3u, 0xad0b422479c1b935uL)
    }
}

interface IInputPanelWindowHandleImpl {
    fun get_AttachedEditWindow32(AttachedEditWindow: COpaquePointer?): Int
    fun put_AttachedEditWindow32(AttachedEditWindow: Int): Int
    fun get_AttachedEditWindow64(AttachedEditWindow: COpaquePointer?): Int
    fun put_AttachedEditWindow64(AttachedEditWindow: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4af81847u, 0xfdc4u, 0x4fc3u, 0xad0b422479c1b935uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4af81847u, 0xfdc4u, 0x4fc3u, 0xad0b422479c1b935uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInputPanelWindowHandleImpl).get_AttachedEditWindow32(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IInputPanelWindowHandleImpl).put_AttachedEditWindow32(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInputPanelWindowHandleImpl).get_AttachedEditWindow64(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IInputPanelWindowHandleImpl).put_AttachedEditWindow64(a0) } },
            ))
        }
    }
}

private fun abiIMathInputControl_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMathInputControl_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMathInputControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMathInputControl_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMathInputControl_11(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiIMathInputControl_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMathInputControl_13(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIMathInputControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMathInputControl_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMathInputControl_16(self: COpaquePointer?, a0: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMathInputControl_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMathInputControl_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMathInputControl_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMathInputControl_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMathInputControl_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMathInputControl_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMathInputControl_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMathInputControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Show(): Int = checkHresult(abiIMathInputControl_7(ptr))
    fun Hide(): Int = checkHresult(abiIMathInputControl_8(ptr))
    fun IsVisible(pvbShown: CPointer<*>?): Int = checkHresult(abiIMathInputControl_9(ptr, pvbShown))
    fun IsVisible(pvbShown: CValuesRef<*>?): Int = memScoped { IsVisible(pvbShown?.getPointer(this)) }
    fun GetPosition(Left: CPointer<*>?, Top: CPointer<*>?, Right: CPointer<*>?, Bottom: CPointer<*>?): Int = checkHresult(abiIMathInputControl_10(ptr, Left, Top, Right, Bottom))
    fun GetPosition(Left: CValuesRef<*>?, Top: CValuesRef<*>?, Right: CValuesRef<*>?, Bottom: CValuesRef<*>?): Int = memScoped { GetPosition(Left?.getPointer(this), Top?.getPointer(this), Right?.getPointer(this), Bottom?.getPointer(this)) }
    fun SetPosition(Left: Int, Top: Int, Right: Int, Bottom: Int): Int = checkHresult(abiIMathInputControl_11(ptr, Left, Top, Right, Bottom))
    fun Clear(): Int = checkHresult(abiIMathInputControl_12(ptr))
    fun SetCustomPaint(Element: Int, Paint: Short): Int = checkHresult(abiIMathInputControl_13(ptr, Element, Paint))
    fun SetCaptionText(CaptionText: CPointer<*>?): Int = checkHresult(abiIMathInputControl_14(ptr, CaptionText))
    fun SetCaptionText(CaptionText: CValuesRef<*>?): Int = memScoped { SetCaptionText(CaptionText?.getPointer(this)) }
    fun LoadInk(Ink: CPointer<*>?): Int = checkHresult(abiIMathInputControl_15(ptr, Ink))
    fun LoadInk(Ink: CValuesRef<*>?): Int = memScoped { LoadInk(Ink?.getPointer(this)) }
    fun SetOwnerWindow(OwnerWindow: Long): Int = checkHresult(abiIMathInputControl_16(ptr, OwnerWindow))
    fun EnableExtendedButtons(Extended: Short): Int = checkHresult(abiIMathInputControl_17(ptr, Extended))
    fun GetPreviewHeight(Height: CPointer<*>?): Int = checkHresult(abiIMathInputControl_18(ptr, Height))
    fun GetPreviewHeight(Height: CValuesRef<*>?): Int = memScoped { GetPreviewHeight(Height?.getPointer(this)) }
    fun SetPreviewHeight(Height: Int): Int = checkHresult(abiIMathInputControl_19(ptr, Height))
    fun EnableAutoGrow(AutoGrow: Short): Int = checkHresult(abiIMathInputControl_20(ptr, AutoGrow))
    fun AddFunctionName(FunctionName: CPointer<*>?): Int = checkHresult(abiIMathInputControl_21(ptr, FunctionName))
    fun AddFunctionName(FunctionName: CValuesRef<*>?): Int = memScoped { AddFunctionName(FunctionName?.getPointer(this)) }
    fun RemoveFunctionName(FunctionName: CPointer<*>?): Int = checkHresult(abiIMathInputControl_22(ptr, FunctionName))
    fun RemoveFunctionName(FunctionName: CValuesRef<*>?): Int = memScoped { RemoveFunctionName(FunctionName?.getPointer(this)) }
    fun GetHoverIcon(HoverImage: CPointer<*>?): Int = checkHresult(abiIMathInputControl_23(ptr, HoverImage))
    fun GetHoverIcon(HoverImage: CValuesRef<*>?): Int = memScoped { GetHoverIcon(HoverImage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba615aau, 0xfac6u, 0x4738u, 0xba5fff09e9fe473euL)
    }
}

interface IMathInputControlImpl : windows.win32.system.com.IDispatchImpl {
    fun Show(): Int
    fun Hide(): Int
    fun IsVisible(pvbShown: COpaquePointer?): Int
    fun GetPosition(Left: COpaquePointer?, Top: COpaquePointer?, Right: COpaquePointer?, Bottom: COpaquePointer?): Int
    fun SetPosition(Left: Int, Top: Int, Right: Int, Bottom: Int): Int
    fun Clear(): Int
    fun SetCustomPaint(Element: Int, Paint: Short): Int
    fun SetCaptionText(CaptionText: COpaquePointer?): Int
    fun LoadInk(Ink: COpaquePointer?): Int
    fun SetOwnerWindow(OwnerWindow: Long): Int
    fun EnableExtendedButtons(Extended: Short): Int
    fun GetPreviewHeight(Height: COpaquePointer?): Int
    fun SetPreviewHeight(Height: Int): Int
    fun EnableAutoGrow(AutoGrow: Short): Int
    fun AddFunctionName(FunctionName: COpaquePointer?): Int
    fun RemoveFunctionName(FunctionName: COpaquePointer?): Int
    fun GetHoverIcon(HoverImage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba615aau, 0xfac6u, 0x4738u, 0xba5fff09e9fe473euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba615aau, 0xfac6u, 0x4738u, 0xba5fff09e9fe473euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).Show() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).Hide() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).IsVisible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).GetPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IMathInputControlImpl).SetPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IMathInputControlImpl).SetCustomPaint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).SetCaptionText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).LoadInk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IMathInputControlImpl).SetOwnerWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMathInputControlImpl).EnableExtendedButtons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).GetPreviewHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMathInputControlImpl).SetPreviewHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMathInputControlImpl).EnableAutoGrow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).AddFunctionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).RemoveFunctionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMathInputControlImpl).GetHoverIcon(a0) } },
            ))
        }
    }
}

class INKMETRIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var iHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iFontAscent: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iFontDescent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var color: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias INK_METRIC_FLAGS = Int

const val IMF_FONT_SELECTED_IN_HDC: Int = 1

const val IMF_ITALIC: Int = 2

const val IMF_BOLD: Int = 4

private fun abiIPenInputPanel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPenInputPanel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPenInputPanel_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPenInputPanel_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPenInputPanel_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPenInputPanel_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPenInputPanel_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenInputPanel_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPenInputPanel_28(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPenInputPanel_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPenInputPanel_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPenInputPanel_31(self: COpaquePointer?, a0: Short): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPenInputPanel(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Busy(Busy: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_7(ptr, Busy))
    fun get_Busy(Busy: CValuesRef<*>?): Int = memScoped { get_Busy(Busy?.getPointer(this)) }
    fun get_Factoid(Factoid: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_8(ptr, Factoid))
    fun get_Factoid(Factoid: CValuesRef<*>?): Int = memScoped { get_Factoid(Factoid?.getPointer(this)) }
    fun put_Factoid(Factoid: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_9(ptr, Factoid))
    fun put_Factoid(Factoid: CValuesRef<*>?): Int = memScoped { put_Factoid(Factoid?.getPointer(this)) }
    fun get_AttachedEditWindow(AttachedEditWindow: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_10(ptr, AttachedEditWindow))
    fun get_AttachedEditWindow(AttachedEditWindow: CValuesRef<*>?): Int = memScoped { get_AttachedEditWindow(AttachedEditWindow?.getPointer(this)) }
    fun put_AttachedEditWindow(AttachedEditWindow: Int): Int = checkHresult(abiIPenInputPanel_11(ptr, AttachedEditWindow))
    fun get_CurrentPanel(CurrentPanel: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_12(ptr, CurrentPanel))
    fun get_CurrentPanel(CurrentPanel: CValuesRef<*>?): Int = memScoped { get_CurrentPanel(CurrentPanel?.getPointer(this)) }
    fun put_CurrentPanel(CurrentPanel: Int): Int = checkHresult(abiIPenInputPanel_13(ptr, CurrentPanel))
    fun get_DefaultPanel(pDefaultPanel: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_14(ptr, pDefaultPanel))
    fun get_DefaultPanel(pDefaultPanel: CValuesRef<*>?): Int = memScoped { get_DefaultPanel(pDefaultPanel?.getPointer(this)) }
    fun put_DefaultPanel(DefaultPanel: Int): Int = checkHresult(abiIPenInputPanel_15(ptr, DefaultPanel))
    fun get_Visible(Visible: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_16(ptr, Visible))
    fun get_Visible(Visible: CValuesRef<*>?): Int = memScoped { get_Visible(Visible?.getPointer(this)) }
    fun put_Visible(Visible: Short): Int = checkHresult(abiIPenInputPanel_17(ptr, Visible))
    fun get_Top(Top: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_18(ptr, Top))
    fun get_Top(Top: CValuesRef<*>?): Int = memScoped { get_Top(Top?.getPointer(this)) }
    fun get_Left(Left: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_19(ptr, Left))
    fun get_Left(Left: CValuesRef<*>?): Int = memScoped { get_Left(Left?.getPointer(this)) }
    fun get_Width(Width: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_20(ptr, Width))
    fun get_Width(Width: CValuesRef<*>?): Int = memScoped { get_Width(Width?.getPointer(this)) }
    fun get_Height(Height: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_21(ptr, Height))
    fun get_Height(Height: CValuesRef<*>?): Int = memScoped { get_Height(Height?.getPointer(this)) }
    fun get_VerticalOffset(VerticalOffset: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_22(ptr, VerticalOffset))
    fun get_VerticalOffset(VerticalOffset: CValuesRef<*>?): Int = memScoped { get_VerticalOffset(VerticalOffset?.getPointer(this)) }
    fun put_VerticalOffset(VerticalOffset: Int): Int = checkHresult(abiIPenInputPanel_23(ptr, VerticalOffset))
    fun get_HorizontalOffset(HorizontalOffset: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_24(ptr, HorizontalOffset))
    fun get_HorizontalOffset(HorizontalOffset: CValuesRef<*>?): Int = memScoped { get_HorizontalOffset(HorizontalOffset?.getPointer(this)) }
    fun put_HorizontalOffset(HorizontalOffset: Int): Int = checkHresult(abiIPenInputPanel_25(ptr, HorizontalOffset))
    fun get_AutoShow(pAutoShow: CPointer<*>?): Int = checkHresult(abiIPenInputPanel_26(ptr, pAutoShow))
    fun get_AutoShow(pAutoShow: CValuesRef<*>?): Int = memScoped { get_AutoShow(pAutoShow?.getPointer(this)) }
    fun put_AutoShow(AutoShow: Short): Int = checkHresult(abiIPenInputPanel_27(ptr, AutoShow))
    fun MoveTo(Left: Int, Top: Int): Int = checkHresult(abiIPenInputPanel_28(ptr, Left, Top))
    fun CommitPendingInput(): Int = checkHresult(abiIPenInputPanel_29(ptr))
    fun Refresh(): Int = checkHresult(abiIPenInputPanel_30(ptr))
    fun EnableTsf(Enable: Short): Int = checkHresult(abiIPenInputPanel_31(ptr, Enable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa7a4083u, 0x5747u, 0x4040u, 0xa1820b0e9fd4fac7uL)
    }
}

interface IPenInputPanelImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Busy(Busy: COpaquePointer?): Int
    fun get_Factoid(Factoid: COpaquePointer?): Int
    fun put_Factoid(Factoid: COpaquePointer?): Int
    fun get_AttachedEditWindow(AttachedEditWindow: COpaquePointer?): Int
    fun put_AttachedEditWindow(AttachedEditWindow: Int): Int
    fun get_CurrentPanel(CurrentPanel: COpaquePointer?): Int
    fun put_CurrentPanel(CurrentPanel: Int): Int
    fun get_DefaultPanel(pDefaultPanel: COpaquePointer?): Int
    fun put_DefaultPanel(DefaultPanel: Int): Int
    fun get_Visible(Visible: COpaquePointer?): Int
    fun put_Visible(Visible: Short): Int
    fun get_Top(Top: COpaquePointer?): Int
    fun get_Left(Left: COpaquePointer?): Int
    fun get_Width(Width: COpaquePointer?): Int
    fun get_Height(Height: COpaquePointer?): Int
    fun get_VerticalOffset(VerticalOffset: COpaquePointer?): Int
    fun put_VerticalOffset(VerticalOffset: Int): Int
    fun get_HorizontalOffset(HorizontalOffset: COpaquePointer?): Int
    fun put_HorizontalOffset(HorizontalOffset: Int): Int
    fun get_AutoShow(pAutoShow: COpaquePointer?): Int
    fun put_AutoShow(AutoShow: Short): Int
    fun MoveTo(Left: Int, Top: Int): Int
    fun CommitPendingInput(): Int
    fun Refresh(): Int
    fun EnableTsf(Enable: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa7a4083u, 0x5747u, 0x4040u, 0xa1820b0e9fd4fac7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa7a4083u, 0x5747u, 0x4040u, 0xa1820b0e9fd4fac7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Busy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Factoid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).put_Factoid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_AttachedEditWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPenInputPanelImpl).put_AttachedEditWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_CurrentPanel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPenInputPanelImpl).put_CurrentPanel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_DefaultPanel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPenInputPanelImpl).put_DefaultPanel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Visible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IPenInputPanelImpl).put_Visible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Top(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Left(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_VerticalOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPenInputPanelImpl).put_VerticalOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_HorizontalOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPenInputPanelImpl).put_HorizontalOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).get_AutoShow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IPenInputPanelImpl).put_AutoShow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IPenInputPanelImpl).MoveTo(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).CommitPendingInput() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPenInputPanelImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IPenInputPanelImpl).EnableTsf(a0) } },
            ))
        }
    }
}

private fun abiIRealTimeStylus_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRealTimeStylus_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRealTimeStylus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRealTimeStylus_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRealTimeStylus_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiIRealTimeStylus_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRealTimeStylus_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRealTimeStylus_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRealTimeStylus_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRealTimeStylus_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus_30(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRealTimeStylus_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRealTimeStylus_33(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

open class IRealTimeStylus(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Enabled(pfEnable: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_3(ptr, pfEnable))
    fun get_Enabled(pfEnable: CValuesRef<*>?): Int = memScoped { get_Enabled(pfEnable?.getPointer(this)) }
    fun put_Enabled(fEnable: Int): Int = checkHresult(abiIRealTimeStylus_4(ptr, fEnable))
    fun get_HWND(phwnd: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_5(ptr, phwnd))
    fun get_HWND(phwnd: CValuesRef<*>?): Int = memScoped { get_HWND(phwnd?.getPointer(this)) }
    fun put_HWND(hwnd: ULong): Int = checkHresult(abiIRealTimeStylus_6(ptr, hwnd))
    fun get_WindowInputRectangle(prcWndInputRect: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_7(ptr, prcWndInputRect))
    fun get_WindowInputRectangle(prcWndInputRect: CValuesRef<*>?): Int = memScoped { get_WindowInputRectangle(prcWndInputRect?.getPointer(this)) }
    fun put_WindowInputRectangle(prcWndInputRect: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_8(ptr, prcWndInputRect))
    fun put_WindowInputRectangle(prcWndInputRect: CValuesRef<*>?): Int = memScoped { put_WindowInputRectangle(prcWndInputRect?.getPointer(this)) }
    fun AddStylusSyncPlugin(iIndex: UInt, piPlugin: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_9(ptr, iIndex, piPlugin))
    fun AddStylusSyncPlugin(iIndex: UInt, piPlugin: CValuesRef<*>?): Int = memScoped { AddStylusSyncPlugin(iIndex, piPlugin?.getPointer(this)) }
    fun RemoveStylusSyncPlugin(iIndex: UInt, ppiPlugin: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_10(ptr, iIndex, ppiPlugin))
    fun RemoveStylusSyncPlugin(iIndex: UInt, ppiPlugin: CValuesRef<*>?): Int = memScoped { RemoveStylusSyncPlugin(iIndex, ppiPlugin?.getPointer(this)) }
    fun RemoveAllStylusSyncPlugins(): Int = checkHresult(abiIRealTimeStylus_11(ptr))
    fun GetStylusSyncPlugin(iIndex: UInt, ppiPlugin: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_12(ptr, iIndex, ppiPlugin))
    fun GetStylusSyncPlugin(iIndex: UInt, ppiPlugin: CValuesRef<*>?): Int = memScoped { GetStylusSyncPlugin(iIndex, ppiPlugin?.getPointer(this)) }
    fun GetStylusSyncPluginCount(pcPlugins: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_13(ptr, pcPlugins))
    fun GetStylusSyncPluginCount(pcPlugins: CValuesRef<*>?): Int = memScoped { GetStylusSyncPluginCount(pcPlugins?.getPointer(this)) }
    fun AddStylusAsyncPlugin(iIndex: UInt, piPlugin: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_14(ptr, iIndex, piPlugin))
    fun AddStylusAsyncPlugin(iIndex: UInt, piPlugin: CValuesRef<*>?): Int = memScoped { AddStylusAsyncPlugin(iIndex, piPlugin?.getPointer(this)) }
    fun RemoveStylusAsyncPlugin(iIndex: UInt, ppiPlugin: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_15(ptr, iIndex, ppiPlugin))
    fun RemoveStylusAsyncPlugin(iIndex: UInt, ppiPlugin: CValuesRef<*>?): Int = memScoped { RemoveStylusAsyncPlugin(iIndex, ppiPlugin?.getPointer(this)) }
    fun RemoveAllStylusAsyncPlugins(): Int = checkHresult(abiIRealTimeStylus_16(ptr))
    fun GetStylusAsyncPlugin(iIndex: UInt, ppiPlugin: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_17(ptr, iIndex, ppiPlugin))
    fun GetStylusAsyncPlugin(iIndex: UInt, ppiPlugin: CValuesRef<*>?): Int = memScoped { GetStylusAsyncPlugin(iIndex, ppiPlugin?.getPointer(this)) }
    fun GetStylusAsyncPluginCount(pcPlugins: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_18(ptr, pcPlugins))
    fun GetStylusAsyncPluginCount(pcPlugins: CValuesRef<*>?): Int = memScoped { GetStylusAsyncPluginCount(pcPlugins?.getPointer(this)) }
    fun get_ChildRealTimeStylusPlugin(ppiRTS: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_19(ptr, ppiRTS))
    fun get_ChildRealTimeStylusPlugin(ppiRTS: CValuesRef<*>?): Int = memScoped { get_ChildRealTimeStylusPlugin(ppiRTS?.getPointer(this)) }
    fun putref_ChildRealTimeStylusPlugin(piRTS: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_20(ptr, piRTS))
    fun putref_ChildRealTimeStylusPlugin(piRTS: CValuesRef<*>?): Int = memScoped { putref_ChildRealTimeStylusPlugin(piRTS?.getPointer(this)) }
    fun AddCustomStylusDataToQueue(sq: Int, pGuidId: CPointer<*>?, cbData: UInt, pbData: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_21(ptr, sq, pGuidId, cbData, pbData))
    fun AddCustomStylusDataToQueue(sq: Int, pGuidId: CValuesRef<*>?, cbData: UInt, pbData: CValuesRef<*>?): Int = memScoped { AddCustomStylusDataToQueue(sq, pGuidId?.getPointer(this), cbData, pbData?.getPointer(this)) }
    fun ClearStylusQueues(): Int = checkHresult(abiIRealTimeStylus_22(ptr))
    fun SetAllTabletsMode(fUseMouseForInput: Int): Int = checkHresult(abiIRealTimeStylus_23(ptr, fUseMouseForInput))
    fun SetSingleTabletMode(piTablet: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_24(ptr, piTablet))
    fun SetSingleTabletMode(piTablet: CValuesRef<*>?): Int = memScoped { SetSingleTabletMode(piTablet?.getPointer(this)) }
    fun GetTablet(ppiSingleTablet: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_25(ptr, ppiSingleTablet))
    fun GetTablet(ppiSingleTablet: CValuesRef<*>?): Int = memScoped { GetTablet(ppiSingleTablet?.getPointer(this)) }
    fun GetTabletContextIdFromTablet(piTablet: CPointer<*>?, ptcid: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_26(ptr, piTablet, ptcid))
    fun GetTabletContextIdFromTablet(piTablet: CValuesRef<*>?, ptcid: CValuesRef<*>?): Int = memScoped { GetTabletContextIdFromTablet(piTablet?.getPointer(this), ptcid?.getPointer(this)) }
    fun GetTabletFromTabletContextId(tcid: UInt, ppiTablet: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_27(ptr, tcid, ppiTablet))
    fun GetTabletFromTabletContextId(tcid: UInt, ppiTablet: CValuesRef<*>?): Int = memScoped { GetTabletFromTabletContextId(tcid, ppiTablet?.getPointer(this)) }
    fun GetAllTabletContextIds(pcTcidCount: CPointer<*>?, ppTcids: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_28(ptr, pcTcidCount, ppTcids))
    fun GetAllTabletContextIds(pcTcidCount: CValuesRef<*>?, ppTcids: CValuesRef<*>?): Int = memScoped { GetAllTabletContextIds(pcTcidCount?.getPointer(this), ppTcids?.getPointer(this)) }
    fun GetStyluses(ppiInkCursors: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_29(ptr, ppiInkCursors))
    fun GetStyluses(ppiInkCursors: CValuesRef<*>?): Int = memScoped { GetStyluses(ppiInkCursors?.getPointer(this)) }
    fun GetStylusForId(sid: UInt, ppiInkCursor: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_30(ptr, sid, ppiInkCursor))
    fun GetStylusForId(sid: UInt, ppiInkCursor: CValuesRef<*>?): Int = memScoped { GetStylusForId(sid, ppiInkCursor?.getPointer(this)) }
    fun SetDesiredPacketDescription(cProperties: UInt, pPropertyGuids: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_31(ptr, cProperties, pPropertyGuids))
    fun SetDesiredPacketDescription(cProperties: UInt, pPropertyGuids: CValuesRef<*>?): Int = memScoped { SetDesiredPacketDescription(cProperties, pPropertyGuids?.getPointer(this)) }
    fun GetDesiredPacketDescription(pcProperties: CPointer<*>?, ppPropertyGuids: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_32(ptr, pcProperties, ppPropertyGuids))
    fun GetDesiredPacketDescription(pcProperties: CValuesRef<*>?, ppPropertyGuids: CValuesRef<*>?): Int = memScoped { GetDesiredPacketDescription(pcProperties?.getPointer(this), ppPropertyGuids?.getPointer(this)) }
    fun GetPacketDescriptionData(tcid: UInt, pfInkToDeviceScaleX: CPointer<*>?, pfInkToDeviceScaleY: CPointer<*>?, pcPacketProperties: CPointer<*>?, ppPacketProperties: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus_33(ptr, tcid, pfInkToDeviceScaleX, pfInkToDeviceScaleY, pcPacketProperties, ppPacketProperties))
    fun GetPacketDescriptionData(tcid: UInt, pfInkToDeviceScaleX: CValuesRef<*>?, pfInkToDeviceScaleY: CValuesRef<*>?, pcPacketProperties: CValuesRef<*>?, ppPacketProperties: CValuesRef<*>?): Int = memScoped { GetPacketDescriptionData(tcid, pfInkToDeviceScaleX?.getPointer(this), pfInkToDeviceScaleY?.getPointer(this), pcPacketProperties?.getPointer(this), ppPacketProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8bb5d22u, 0x3144u, 0x4a7bu, 0x93cdf34a16be513auL)
    }
}

interface IRealTimeStylusImpl {
    fun get_Enabled(pfEnable: COpaquePointer?): Int
    fun put_Enabled(fEnable: Int): Int
    fun get_HWND(phwnd: COpaquePointer?): Int
    fun put_HWND(hwnd: ULong): Int
    fun get_WindowInputRectangle(prcWndInputRect: COpaquePointer?): Int
    fun put_WindowInputRectangle(prcWndInputRect: COpaquePointer?): Int
    fun AddStylusSyncPlugin(iIndex: UInt, piPlugin: COpaquePointer?): Int
    fun RemoveStylusSyncPlugin(iIndex: UInt, ppiPlugin: COpaquePointer?): Int
    fun RemoveAllStylusSyncPlugins(): Int
    fun GetStylusSyncPlugin(iIndex: UInt, ppiPlugin: COpaquePointer?): Int
    fun GetStylusSyncPluginCount(pcPlugins: COpaquePointer?): Int
    fun AddStylusAsyncPlugin(iIndex: UInt, piPlugin: COpaquePointer?): Int
    fun RemoveStylusAsyncPlugin(iIndex: UInt, ppiPlugin: COpaquePointer?): Int
    fun RemoveAllStylusAsyncPlugins(): Int
    fun GetStylusAsyncPlugin(iIndex: UInt, ppiPlugin: COpaquePointer?): Int
    fun GetStylusAsyncPluginCount(pcPlugins: COpaquePointer?): Int
    fun get_ChildRealTimeStylusPlugin(ppiRTS: COpaquePointer?): Int
    fun putref_ChildRealTimeStylusPlugin(piRTS: COpaquePointer?): Int
    fun AddCustomStylusDataToQueue(sq: Int, pGuidId: COpaquePointer?, cbData: UInt, pbData: COpaquePointer?): Int
    fun ClearStylusQueues(): Int
    fun SetAllTabletsMode(fUseMouseForInput: Int): Int
    fun SetSingleTabletMode(piTablet: COpaquePointer?): Int
    fun GetTablet(ppiSingleTablet: COpaquePointer?): Int
    fun GetTabletContextIdFromTablet(piTablet: COpaquePointer?, ptcid: COpaquePointer?): Int
    fun GetTabletFromTabletContextId(tcid: UInt, ppiTablet: COpaquePointer?): Int
    fun GetAllTabletContextIds(pcTcidCount: COpaquePointer?, ppTcids: COpaquePointer?): Int
    fun GetStyluses(ppiInkCursors: COpaquePointer?): Int
    fun GetStylusForId(sid: UInt, ppiInkCursor: COpaquePointer?): Int
    fun SetDesiredPacketDescription(cProperties: UInt, pPropertyGuids: COpaquePointer?): Int
    fun GetDesiredPacketDescription(pcProperties: COpaquePointer?, ppPropertyGuids: COpaquePointer?): Int
    fun GetPacketDescriptionData(tcid: UInt, pfInkToDeviceScaleX: COpaquePointer?, pfInkToDeviceScaleY: COpaquePointer?, pcPacketProperties: COpaquePointer?, ppPacketProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8bb5d22u, 0x3144u, 0x4a7bu, 0x93cdf34a16be513auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8bb5d22u, 0x3144u, 0x4a7bu, 0x93cdf34a16be513auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRealTimeStylusImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).get_HWND(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IRealTimeStylusImpl).put_HWND(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).get_WindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).put_WindowInputRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).AddStylusSyncPlugin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).RemoveStylusSyncPlugin(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).RemoveAllStylusSyncPlugins() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetStylusSyncPlugin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetStylusSyncPluginCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).AddStylusAsyncPlugin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).RemoveStylusAsyncPlugin(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).RemoveAllStylusAsyncPlugins() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetStylusAsyncPlugin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetStylusAsyncPluginCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).get_ChildRealTimeStylusPlugin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).putref_ChildRealTimeStylusPlugin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).AddCustomStylusDataToQueue(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).ClearStylusQueues() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRealTimeStylusImpl).SetAllTabletsMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).SetSingleTabletMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetTablet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetTabletContextIdFromTablet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetTabletFromTabletContextId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetAllTabletContextIds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetStyluses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetStylusForId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).SetDesiredPacketDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetDesiredPacketDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IRealTimeStylusImpl).GetPacketDescriptionData(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIRealTimeStylus2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus2_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRealTimeStylus2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_FlicksEnabled(pfEnable: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus2_3(ptr, pfEnable))
    fun get_FlicksEnabled(pfEnable: CValuesRef<*>?): Int = memScoped { get_FlicksEnabled(pfEnable?.getPointer(this)) }
    fun put_FlicksEnabled(fEnable: Int): Int = checkHresult(abiIRealTimeStylus2_4(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5f2a6cdu, 0x3179u, 0x4a3eu, 0xb9c4bb5865962be2uL)
    }
}

interface IRealTimeStylus2Impl {
    fun get_FlicksEnabled(pfEnable: COpaquePointer?): Int
    fun put_FlicksEnabled(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5f2a6cdu, 0x3179u, 0x4a3eu, 0xb9c4bb5865962be2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5f2a6cdu, 0x3179u, 0x4a3eu, 0xb9c4bb5865962be2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylus2Impl).get_FlicksEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRealTimeStylus2Impl).put_FlicksEnabled(a0) } },
            ))
        }
    }
}

private fun abiIRealTimeStylus3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRealTimeStylus3_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRealTimeStylus3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_MultiTouchEnabled(pfEnable: CPointer<*>?): Int = checkHresult(abiIRealTimeStylus3_3(ptr, pfEnable))
    fun get_MultiTouchEnabled(pfEnable: CValuesRef<*>?): Int = memScoped { get_MultiTouchEnabled(pfEnable?.getPointer(this)) }
    fun put_MultiTouchEnabled(fEnable: Int): Int = checkHresult(abiIRealTimeStylus3_4(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd70230a3u, 0x6986u, 0x4051u, 0xb57a1cf69f4d9db5uL)
    }
}

interface IRealTimeStylus3Impl {
    fun get_MultiTouchEnabled(pfEnable: COpaquePointer?): Int
    fun put_MultiTouchEnabled(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd70230a3u, 0x6986u, 0x4051u, 0xb57a1cf69f4d9db5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd70230a3u, 0x6986u, 0x4051u, 0xb57a1cf69f4d9db5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRealTimeStylus3Impl).get_MultiTouchEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRealTimeStylus3Impl).put_MultiTouchEnabled(a0) } },
            ))
        }
    }
}

private fun abiIRealTimeStylusSynchronization_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRealTimeStylusSynchronization_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRealTimeStylusSynchronization(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcquireLock(lock: Int): Int = checkHresult(abiIRealTimeStylusSynchronization_3(ptr, lock))
    fun ReleaseLock(lock: Int): Int = checkHresult(abiIRealTimeStylusSynchronization_4(ptr, lock))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa87eab8u, 0xab4au, 0x4ceau, 0xb5cb46d84c6a2509uL)
    }
}

interface IRealTimeStylusSynchronizationImpl {
    fun AcquireLock(lock: Int): Int
    fun ReleaseLock(lock: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa87eab8u, 0xab4au, 0x4ceau, 0xb5cb46d84c6a2509uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa87eab8u, 0xab4au, 0x4ceau, 0xb5cb46d84c6a2509uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRealTimeStylusSynchronizationImpl).AcquireLock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRealTimeStylusSynchronizationImpl).ReleaseLock(a0) } },
            ))
        }
    }
}

open class ISketchInk(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4563688u, 0x98ebu, 0x4646u, 0xb27944da14d45748uL)
    }
}

interface ISketchInkImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4563688u, 0x98ebu, 0x4646u, 0xb27944da14d45748uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb4563688u, 0x98ebu, 0x4646u, 0xb27944da14d45748uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISketchInkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISketchInkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISketchInkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISketchInkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIStrokeBuilder_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Float, a5: Float, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Float, Float, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4, a5, address(a6))

private fun abiIStrokeBuilder_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: Float, a6: Float, a7: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Float, Float, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4), a5, a6, address(a7))

private fun abiIStrokeBuilder_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIStrokeBuilder_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIStrokeBuilder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStrokeBuilder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStrokeBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateStroke(cPktBuffLength: UInt, pPackets: CPointer<*>?, cPacketProperties: UInt, pPacketProperties: CPointer<*>?, fInkToDeviceScaleX: Float, fInkToDeviceScaleY: Float, ppIInkStroke: CPointer<*>?): Int = checkHresult(abiIStrokeBuilder_3(ptr, cPktBuffLength, pPackets, cPacketProperties, pPacketProperties, fInkToDeviceScaleX, fInkToDeviceScaleY, ppIInkStroke))
    fun CreateStroke(cPktBuffLength: UInt, pPackets: CValuesRef<*>?, cPacketProperties: UInt, pPacketProperties: CValuesRef<*>?, fInkToDeviceScaleX: Float, fInkToDeviceScaleY: Float, ppIInkStroke: CValuesRef<*>?): Int = memScoped { CreateStroke(cPktBuffLength, pPackets?.getPointer(this), cPacketProperties, pPacketProperties?.getPointer(this), fInkToDeviceScaleX, fInkToDeviceScaleY, ppIInkStroke?.getPointer(this)) }
    fun BeginStroke(tcid: UInt, sid: UInt, pPacket: CPointer<*>?, cPacketProperties: UInt, pPacketProperties: CPointer<*>?, fInkToDeviceScaleX: Float, fInkToDeviceScaleY: Float, ppIInkStroke: CPointer<*>?): Int = checkHresult(abiIStrokeBuilder_4(ptr, tcid, sid, pPacket, cPacketProperties, pPacketProperties, fInkToDeviceScaleX, fInkToDeviceScaleY, ppIInkStroke))
    fun BeginStroke(tcid: UInt, sid: UInt, pPacket: CValuesRef<*>?, cPacketProperties: UInt, pPacketProperties: CValuesRef<*>?, fInkToDeviceScaleX: Float, fInkToDeviceScaleY: Float, ppIInkStroke: CValuesRef<*>?): Int = memScoped { BeginStroke(tcid, sid, pPacket?.getPointer(this), cPacketProperties, pPacketProperties?.getPointer(this), fInkToDeviceScaleX, fInkToDeviceScaleY, ppIInkStroke?.getPointer(this)) }
    fun AppendPackets(tcid: UInt, sid: UInt, cPktBuffLength: UInt, pPackets: CPointer<*>?): Int = checkHresult(abiIStrokeBuilder_5(ptr, tcid, sid, cPktBuffLength, pPackets))
    fun AppendPackets(tcid: UInt, sid: UInt, cPktBuffLength: UInt, pPackets: CValuesRef<*>?): Int = memScoped { AppendPackets(tcid, sid, cPktBuffLength, pPackets?.getPointer(this)) }
    fun EndStroke(tcid: UInt, sid: UInt, ppIInkStroke: CPointer<*>?, pDirtyRect: CPointer<*>?): Int = checkHresult(abiIStrokeBuilder_6(ptr, tcid, sid, ppIInkStroke, pDirtyRect))
    fun EndStroke(tcid: UInt, sid: UInt, ppIInkStroke: CValuesRef<*>?, pDirtyRect: CValuesRef<*>?): Int = memScoped { EndStroke(tcid, sid, ppIInkStroke?.getPointer(this), pDirtyRect?.getPointer(this)) }
    fun get_Ink(ppiInkObj: CPointer<*>?): Int = checkHresult(abiIStrokeBuilder_7(ptr, ppiInkObj))
    fun get_Ink(ppiInkObj: CValuesRef<*>?): Int = memScoped { get_Ink(ppiInkObj?.getPointer(this)) }
    fun putref_Ink(piInkObj: CPointer<*>?): Int = checkHresult(abiIStrokeBuilder_8(ptr, piInkObj))
    fun putref_Ink(piInkObj: CValuesRef<*>?): Int = memScoped { putref_Ink(piInkObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5fd4e2du, 0xc44bu, 0x4092u, 0x9177260905eb672buL)
    }
}

interface IStrokeBuilderImpl {
    fun CreateStroke(cPktBuffLength: UInt, pPackets: COpaquePointer?, cPacketProperties: UInt, pPacketProperties: COpaquePointer?, fInkToDeviceScaleX: Float, fInkToDeviceScaleY: Float, ppIInkStroke: COpaquePointer?): Int
    fun BeginStroke(tcid: UInt, sid: UInt, pPacket: COpaquePointer?, cPacketProperties: UInt, pPacketProperties: COpaquePointer?, fInkToDeviceScaleX: Float, fInkToDeviceScaleY: Float, ppIInkStroke: COpaquePointer?): Int
    fun AppendPackets(tcid: UInt, sid: UInt, cPktBuffLength: UInt, pPackets: COpaquePointer?): Int
    fun EndStroke(tcid: UInt, sid: UInt, ppIInkStroke: COpaquePointer?, pDirtyRect: COpaquePointer?): Int
    fun get_Ink(ppiInkObj: COpaquePointer?): Int
    fun putref_Ink(piInkObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5fd4e2du, 0xc44bu, 0x4092u, 0x9177260905eb672buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5fd4e2du, 0xc44bu, 0x4092u, 0x9177260905eb672buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: Float, a5: Float, a6: COpaquePointer? -> implemented(self) { (it as IStrokeBuilderImpl).CreateStroke(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IStrokeBuilderImpl).BeginStroke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IStrokeBuilderImpl).AppendPackets(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStrokeBuilderImpl).EndStroke(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStrokeBuilderImpl).get_Ink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStrokeBuilderImpl).putref_Ink(a0) } },
            ))
        }
    }
}

open class IStylusAsyncPlugin(ptr: COpaquePointer) : IStylusPlugin(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7cca85au, 0x31bcu, 0x4cd2u, 0xaadc3289a3af11c8uL)
    }
}

interface IStylusAsyncPluginImpl : IStylusPluginImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7cca85au, 0x31bcu, 0x4cd2u, 0xaadc3289a3af11c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7cca85au, 0x31bcu, 0x4cd2u, 0xaadc3289a3af11c8uL), guidOf(0xa81436d8u, 0x4757u, 0x4fd1u, 0xa185133f97c6c545uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).RealTimeStylusEnabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).RealTimeStylusDisabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IStylusAsyncPluginImpl).StylusInRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IStylusAsyncPluginImpl).StylusOutOfRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).StylusDown(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).StylusUp(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).StylusButtonDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).StylusButtonUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).InAirPackets(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).Packets(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).CustomStylusDataAdded(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).TabletAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IStylusAsyncPluginImpl).TabletRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).Error(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).UpdateMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylusAsyncPluginImpl).DataInterest(a0) } },
            ))
        }
    }
}

private fun abiIStylusPlugin_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStylusPlugin_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStylusPlugin_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIStylusPlugin_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIStylusPlugin_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIStylusPlugin_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIStylusPlugin_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIStylusPlugin_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIStylusPlugin_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiIStylusPlugin_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiIStylusPlugin_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIStylusPlugin_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UShort, a4: CValue<SYSTEM_EVENT_DATA>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), byValue(a4.getPointer(this), sizeOf<SYSTEM_EVENT_DATA>())) }

private fun abiIStylusPlugin_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStylusPlugin_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIStylusPlugin_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

private fun abiIStylusPlugin_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylusPlugin_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStylusPlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RealTimeStylusEnabled(piRtsSrc: CPointer<*>?, cTcidCount: UInt, pTcids: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_3(ptr, piRtsSrc, cTcidCount, pTcids))
    fun RealTimeStylusEnabled(piRtsSrc: CValuesRef<*>?, cTcidCount: UInt, pTcids: CValuesRef<*>?): Int = memScoped { RealTimeStylusEnabled(piRtsSrc?.getPointer(this), cTcidCount, pTcids?.getPointer(this)) }
    fun RealTimeStylusDisabled(piRtsSrc: CPointer<*>?, cTcidCount: UInt, pTcids: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_4(ptr, piRtsSrc, cTcidCount, pTcids))
    fun RealTimeStylusDisabled(piRtsSrc: CValuesRef<*>?, cTcidCount: UInt, pTcids: CValuesRef<*>?): Int = memScoped { RealTimeStylusDisabled(piRtsSrc?.getPointer(this), cTcidCount, pTcids?.getPointer(this)) }
    fun StylusInRange(piRtsSrc: CPointer<*>?, tcid: UInt, sid: UInt): Int = checkHresult(abiIStylusPlugin_5(ptr, piRtsSrc, tcid, sid))
    fun StylusInRange(piRtsSrc: CValuesRef<*>?, tcid: UInt, sid: UInt): Int = memScoped { StylusInRange(piRtsSrc?.getPointer(this), tcid, sid) }
    fun StylusOutOfRange(piRtsSrc: CPointer<*>?, tcid: UInt, sid: UInt): Int = checkHresult(abiIStylusPlugin_6(ptr, piRtsSrc, tcid, sid))
    fun StylusOutOfRange(piRtsSrc: CValuesRef<*>?, tcid: UInt, sid: UInt): Int = memScoped { StylusOutOfRange(piRtsSrc?.getPointer(this), tcid, sid) }
    fun StylusDown(piRtsSrc: CPointer<*>?, pStylusInfo: CPointer<*>?, cPropCountPerPkt: UInt, pPacket: CPointer<*>?, ppInOutPkt: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_7(ptr, piRtsSrc, pStylusInfo, cPropCountPerPkt, pPacket, ppInOutPkt))
    fun StylusDown(piRtsSrc: CValuesRef<*>?, pStylusInfo: CValuesRef<*>?, cPropCountPerPkt: UInt, pPacket: CValuesRef<*>?, ppInOutPkt: CValuesRef<*>?): Int = memScoped { StylusDown(piRtsSrc?.getPointer(this), pStylusInfo?.getPointer(this), cPropCountPerPkt, pPacket?.getPointer(this), ppInOutPkt?.getPointer(this)) }
    fun StylusUp(piRtsSrc: CPointer<*>?, pStylusInfo: CPointer<*>?, cPropCountPerPkt: UInt, pPacket: CPointer<*>?, ppInOutPkt: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_8(ptr, piRtsSrc, pStylusInfo, cPropCountPerPkt, pPacket, ppInOutPkt))
    fun StylusUp(piRtsSrc: CValuesRef<*>?, pStylusInfo: CValuesRef<*>?, cPropCountPerPkt: UInt, pPacket: CValuesRef<*>?, ppInOutPkt: CValuesRef<*>?): Int = memScoped { StylusUp(piRtsSrc?.getPointer(this), pStylusInfo?.getPointer(this), cPropCountPerPkt, pPacket?.getPointer(this), ppInOutPkt?.getPointer(this)) }
    fun StylusButtonDown(piRtsSrc: CPointer<*>?, sid: UInt, pGuidStylusButton: CPointer<*>?, pStylusPos: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_9(ptr, piRtsSrc, sid, pGuidStylusButton, pStylusPos))
    fun StylusButtonDown(piRtsSrc: CValuesRef<*>?, sid: UInt, pGuidStylusButton: CValuesRef<*>?, pStylusPos: CValuesRef<*>?): Int = memScoped { StylusButtonDown(piRtsSrc?.getPointer(this), sid, pGuidStylusButton?.getPointer(this), pStylusPos?.getPointer(this)) }
    fun StylusButtonUp(piRtsSrc: CPointer<*>?, sid: UInt, pGuidStylusButton: CPointer<*>?, pStylusPos: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_10(ptr, piRtsSrc, sid, pGuidStylusButton, pStylusPos))
    fun StylusButtonUp(piRtsSrc: CValuesRef<*>?, sid: UInt, pGuidStylusButton: CValuesRef<*>?, pStylusPos: CValuesRef<*>?): Int = memScoped { StylusButtonUp(piRtsSrc?.getPointer(this), sid, pGuidStylusButton?.getPointer(this), pStylusPos?.getPointer(this)) }
    fun InAirPackets(piRtsSrc: CPointer<*>?, pStylusInfo: CPointer<*>?, cPktCount: UInt, cPktBuffLength: UInt, pPackets: CPointer<*>?, pcInOutPkts: CPointer<*>?, ppInOutPkts: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_11(ptr, piRtsSrc, pStylusInfo, cPktCount, cPktBuffLength, pPackets, pcInOutPkts, ppInOutPkts))
    fun InAirPackets(piRtsSrc: CValuesRef<*>?, pStylusInfo: CValuesRef<*>?, cPktCount: UInt, cPktBuffLength: UInt, pPackets: CValuesRef<*>?, pcInOutPkts: CValuesRef<*>?, ppInOutPkts: CValuesRef<*>?): Int = memScoped { InAirPackets(piRtsSrc?.getPointer(this), pStylusInfo?.getPointer(this), cPktCount, cPktBuffLength, pPackets?.getPointer(this), pcInOutPkts?.getPointer(this), ppInOutPkts?.getPointer(this)) }
    fun Packets(piRtsSrc: CPointer<*>?, pStylusInfo: CPointer<*>?, cPktCount: UInt, cPktBuffLength: UInt, pPackets: CPointer<*>?, pcInOutPkts: CPointer<*>?, ppInOutPkts: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_12(ptr, piRtsSrc, pStylusInfo, cPktCount, cPktBuffLength, pPackets, pcInOutPkts, ppInOutPkts))
    fun Packets(piRtsSrc: CValuesRef<*>?, pStylusInfo: CValuesRef<*>?, cPktCount: UInt, cPktBuffLength: UInt, pPackets: CValuesRef<*>?, pcInOutPkts: CValuesRef<*>?, ppInOutPkts: CValuesRef<*>?): Int = memScoped { Packets(piRtsSrc?.getPointer(this), pStylusInfo?.getPointer(this), cPktCount, cPktBuffLength, pPackets?.getPointer(this), pcInOutPkts?.getPointer(this), ppInOutPkts?.getPointer(this)) }
    fun CustomStylusDataAdded(piRtsSrc: CPointer<*>?, pGuidId: CPointer<*>?, cbData: UInt, pbData: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_13(ptr, piRtsSrc, pGuidId, cbData, pbData))
    fun CustomStylusDataAdded(piRtsSrc: CValuesRef<*>?, pGuidId: CValuesRef<*>?, cbData: UInt, pbData: CValuesRef<*>?): Int = memScoped { CustomStylusDataAdded(piRtsSrc?.getPointer(this), pGuidId?.getPointer(this), cbData, pbData?.getPointer(this)) }
    fun SystemEvent(piRtsSrc: CPointer<*>?, tcid: UInt, sid: UInt, event: UShort, eventdata: CValue<SYSTEM_EVENT_DATA>): Int = checkHresult(abiIStylusPlugin_14(ptr, piRtsSrc, tcid, sid, event, eventdata))
    fun SystemEvent(piRtsSrc: CValuesRef<*>?, tcid: UInt, sid: UInt, event: UShort, eventdata: CValue<SYSTEM_EVENT_DATA>): Int = memScoped { SystemEvent(piRtsSrc?.getPointer(this), tcid, sid, event, eventdata) }
    fun TabletAdded(piRtsSrc: CPointer<*>?, piTablet: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_15(ptr, piRtsSrc, piTablet))
    fun TabletAdded(piRtsSrc: CValuesRef<*>?, piTablet: CValuesRef<*>?): Int = memScoped { TabletAdded(piRtsSrc?.getPointer(this), piTablet?.getPointer(this)) }
    fun TabletRemoved(piRtsSrc: CPointer<*>?, iTabletIndex: Int): Int = checkHresult(abiIStylusPlugin_16(ptr, piRtsSrc, iTabletIndex))
    fun TabletRemoved(piRtsSrc: CValuesRef<*>?, iTabletIndex: Int): Int = memScoped { TabletRemoved(piRtsSrc?.getPointer(this), iTabletIndex) }
    fun Error(piRtsSrc: CPointer<*>?, piPlugin: CPointer<*>?, dataInterest: Int, hrErrorCode: Int, lptrKey: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_17(ptr, piRtsSrc, piPlugin, dataInterest, hrErrorCode, lptrKey))
    fun Error(piRtsSrc: CValuesRef<*>?, piPlugin: CValuesRef<*>?, dataInterest: Int, hrErrorCode: Int, lptrKey: CValuesRef<*>?): Int = memScoped { Error(piRtsSrc?.getPointer(this), piPlugin?.getPointer(this), dataInterest, hrErrorCode, lptrKey?.getPointer(this)) }
    fun UpdateMapping(piRtsSrc: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_18(ptr, piRtsSrc))
    fun UpdateMapping(piRtsSrc: CValuesRef<*>?): Int = memScoped { UpdateMapping(piRtsSrc?.getPointer(this)) }
    fun DataInterest(pDataInterest: CPointer<*>?): Int = checkHresult(abiIStylusPlugin_19(ptr, pDataInterest))
    fun DataInterest(pDataInterest: CValuesRef<*>?): Int = memScoped { DataInterest(pDataInterest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa81436d8u, 0x4757u, 0x4fd1u, 0xa185133f97c6c545uL)
    }
}

interface IStylusPluginImpl {
    fun RealTimeStylusEnabled(piRtsSrc: COpaquePointer?, cTcidCount: UInt, pTcids: COpaquePointer?): Int
    fun RealTimeStylusDisabled(piRtsSrc: COpaquePointer?, cTcidCount: UInt, pTcids: COpaquePointer?): Int
    fun StylusInRange(piRtsSrc: COpaquePointer?, tcid: UInt, sid: UInt): Int
    fun StylusOutOfRange(piRtsSrc: COpaquePointer?, tcid: UInt, sid: UInt): Int
    fun StylusDown(piRtsSrc: COpaquePointer?, pStylusInfo: COpaquePointer?, cPropCountPerPkt: UInt, pPacket: COpaquePointer?, ppInOutPkt: COpaquePointer?): Int
    fun StylusUp(piRtsSrc: COpaquePointer?, pStylusInfo: COpaquePointer?, cPropCountPerPkt: UInt, pPacket: COpaquePointer?, ppInOutPkt: COpaquePointer?): Int
    fun StylusButtonDown(piRtsSrc: COpaquePointer?, sid: UInt, pGuidStylusButton: COpaquePointer?, pStylusPos: COpaquePointer?): Int
    fun StylusButtonUp(piRtsSrc: COpaquePointer?, sid: UInt, pGuidStylusButton: COpaquePointer?, pStylusPos: COpaquePointer?): Int
    fun InAirPackets(piRtsSrc: COpaquePointer?, pStylusInfo: COpaquePointer?, cPktCount: UInt, cPktBuffLength: UInt, pPackets: COpaquePointer?, pcInOutPkts: COpaquePointer?, ppInOutPkts: COpaquePointer?): Int
    fun Packets(piRtsSrc: COpaquePointer?, pStylusInfo: COpaquePointer?, cPktCount: UInt, cPktBuffLength: UInt, pPackets: COpaquePointer?, pcInOutPkts: COpaquePointer?, ppInOutPkts: COpaquePointer?): Int
    fun CustomStylusDataAdded(piRtsSrc: COpaquePointer?, pGuidId: COpaquePointer?, cbData: UInt, pbData: COpaquePointer?): Int
    fun TabletAdded(piRtsSrc: COpaquePointer?, piTablet: COpaquePointer?): Int
    fun TabletRemoved(piRtsSrc: COpaquePointer?, iTabletIndex: Int): Int
    fun Error(piRtsSrc: COpaquePointer?, piPlugin: COpaquePointer?, dataInterest: Int, hrErrorCode: Int, lptrKey: COpaquePointer?): Int
    fun UpdateMapping(piRtsSrc: COpaquePointer?): Int
    fun DataInterest(pDataInterest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa81436d8u, 0x4757u, 0x4fd1u, 0xa185133f97c6c545uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa81436d8u, 0x4757u, 0x4fd1u, 0xa185133f97c6c545uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).RealTimeStylusEnabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).RealTimeStylusDisabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IStylusPluginImpl).StylusInRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IStylusPluginImpl).StylusOutOfRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).StylusDown(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).StylusUp(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).StylusButtonDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).StylusButtonUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).InAirPackets(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).Packets(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).CustomStylusDataAdded(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).TabletAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IStylusPluginImpl).TabletRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).Error(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).UpdateMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylusPluginImpl).DataInterest(a0) } },
            ))
        }
    }
}

open class IStylusSyncPlugin(ptr: COpaquePointer) : IStylusPlugin(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa157b174u, 0x482fu, 0x4d71u, 0xa3f63a41ddd11be9uL)
    }
}

interface IStylusSyncPluginImpl : IStylusPluginImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa157b174u, 0x482fu, 0x4d71u, 0xa3f63a41ddd11be9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa157b174u, 0x482fu, 0x4d71u, 0xa3f63a41ddd11be9uL), guidOf(0xa81436d8u, 0x4757u, 0x4fd1u, 0xa185133f97c6c545uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).RealTimeStylusEnabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).RealTimeStylusDisabled(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IStylusSyncPluginImpl).StylusInRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IStylusSyncPluginImpl).StylusOutOfRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).StylusDown(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).StylusUp(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).StylusButtonDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).StylusButtonUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).InAirPackets(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).Packets(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).CustomStylusDataAdded(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).TabletAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IStylusSyncPluginImpl).TabletRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).Error(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).UpdateMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylusSyncPluginImpl).DataInterest(a0) } },
            ))
        }
    }
}

private fun abiITextInputPanel_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextInputPanel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextInputPanel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextInputPanel_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextInputPanel_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextInputPanel_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanel_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextInputPanel_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextInputPanel_24(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextInputPanel_25(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanel_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITextInputPanel_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextInputPanel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AttachedEditWindow(AttachedEditWindow: CPointer<*>?): Int = checkHresult(abiITextInputPanel_3(ptr, AttachedEditWindow))
    fun get_AttachedEditWindow(AttachedEditWindow: CValuesRef<*>?): Int = memScoped { get_AttachedEditWindow(AttachedEditWindow?.getPointer(this)) }
    fun put_AttachedEditWindow(AttachedEditWindow: CPointer<*>?): Int = checkHresult(abiITextInputPanel_4(ptr, AttachedEditWindow))
    fun put_AttachedEditWindow(AttachedEditWindow: CValuesRef<*>?): Int = memScoped { put_AttachedEditWindow(AttachedEditWindow?.getPointer(this)) }
    fun get_CurrentInteractionMode(CurrentInteractionMode: CPointer<*>?): Int = checkHresult(abiITextInputPanel_5(ptr, CurrentInteractionMode))
    fun get_CurrentInteractionMode(CurrentInteractionMode: CValuesRef<*>?): Int = memScoped { get_CurrentInteractionMode(CurrentInteractionMode?.getPointer(this)) }
    fun get_DefaultInPlaceState(State: CPointer<*>?): Int = checkHresult(abiITextInputPanel_6(ptr, State))
    fun get_DefaultInPlaceState(State: CValuesRef<*>?): Int = memScoped { get_DefaultInPlaceState(State?.getPointer(this)) }
    fun put_DefaultInPlaceState(State: Int): Int = checkHresult(abiITextInputPanel_7(ptr, State))
    fun get_CurrentInPlaceState(State: CPointer<*>?): Int = checkHresult(abiITextInputPanel_8(ptr, State))
    fun get_CurrentInPlaceState(State: CValuesRef<*>?): Int = memScoped { get_CurrentInPlaceState(State?.getPointer(this)) }
    fun get_DefaultInputArea(Area: CPointer<*>?): Int = checkHresult(abiITextInputPanel_9(ptr, Area))
    fun get_DefaultInputArea(Area: CValuesRef<*>?): Int = memScoped { get_DefaultInputArea(Area?.getPointer(this)) }
    fun put_DefaultInputArea(Area: Int): Int = checkHresult(abiITextInputPanel_10(ptr, Area))
    fun get_CurrentInputArea(Area: CPointer<*>?): Int = checkHresult(abiITextInputPanel_11(ptr, Area))
    fun get_CurrentInputArea(Area: CValuesRef<*>?): Int = memScoped { get_CurrentInputArea(Area?.getPointer(this)) }
    fun get_CurrentCorrectionMode(Mode: CPointer<*>?): Int = checkHresult(abiITextInputPanel_12(ptr, Mode))
    fun get_CurrentCorrectionMode(Mode: CValuesRef<*>?): Int = memScoped { get_CurrentCorrectionMode(Mode?.getPointer(this)) }
    fun get_PreferredInPlaceDirection(Direction: CPointer<*>?): Int = checkHresult(abiITextInputPanel_13(ptr, Direction))
    fun get_PreferredInPlaceDirection(Direction: CValuesRef<*>?): Int = memScoped { get_PreferredInPlaceDirection(Direction?.getPointer(this)) }
    fun put_PreferredInPlaceDirection(Direction: Int): Int = checkHresult(abiITextInputPanel_14(ptr, Direction))
    fun get_ExpandPostInsertionCorrection(Expand: CPointer<*>?): Int = checkHresult(abiITextInputPanel_15(ptr, Expand))
    fun get_ExpandPostInsertionCorrection(Expand: CValuesRef<*>?): Int = memScoped { get_ExpandPostInsertionCorrection(Expand?.getPointer(this)) }
    fun put_ExpandPostInsertionCorrection(Expand: Int): Int = checkHresult(abiITextInputPanel_16(ptr, Expand))
    fun get_InPlaceVisibleOnFocus(Visible: CPointer<*>?): Int = checkHresult(abiITextInputPanel_17(ptr, Visible))
    fun get_InPlaceVisibleOnFocus(Visible: CValuesRef<*>?): Int = memScoped { get_InPlaceVisibleOnFocus(Visible?.getPointer(this)) }
    fun put_InPlaceVisibleOnFocus(Visible: Int): Int = checkHresult(abiITextInputPanel_18(ptr, Visible))
    fun get_InPlaceBoundingRectangle(BoundingRectangle: CPointer<*>?): Int = checkHresult(abiITextInputPanel_19(ptr, BoundingRectangle))
    fun get_InPlaceBoundingRectangle(BoundingRectangle: CValuesRef<*>?): Int = memScoped { get_InPlaceBoundingRectangle(BoundingRectangle?.getPointer(this)) }
    fun get_PopUpCorrectionHeight(Height: CPointer<*>?): Int = checkHresult(abiITextInputPanel_20(ptr, Height))
    fun get_PopUpCorrectionHeight(Height: CValuesRef<*>?): Int = memScoped { get_PopUpCorrectionHeight(Height?.getPointer(this)) }
    fun get_PopDownCorrectionHeight(Height: CPointer<*>?): Int = checkHresult(abiITextInputPanel_21(ptr, Height))
    fun get_PopDownCorrectionHeight(Height: CValuesRef<*>?): Int = memScoped { get_PopDownCorrectionHeight(Height?.getPointer(this)) }
    fun CommitPendingInput(): Int = checkHresult(abiITextInputPanel_22(ptr))
    fun SetInPlaceVisibility(Visible: Int): Int = checkHresult(abiITextInputPanel_23(ptr, Visible))
    fun SetInPlacePosition(xPosition: Int, yPosition: Int, position: Int): Int = checkHresult(abiITextInputPanel_24(ptr, xPosition, yPosition, position))
    fun SetInPlaceHoverTargetPosition(xPosition: Int, yPosition: Int): Int = checkHresult(abiITextInputPanel_25(ptr, xPosition, yPosition))
    fun Advise(EventSink: CPointer<*>?, EventMask: UInt): Int = checkHresult(abiITextInputPanel_26(ptr, EventSink, EventMask))
    fun Advise(EventSink: CValuesRef<*>?, EventMask: UInt): Int = memScoped { Advise(EventSink?.getPointer(this), EventMask) }
    fun Unadvise(EventSink: CPointer<*>?): Int = checkHresult(abiITextInputPanel_27(ptr, EventSink))
    fun Unadvise(EventSink: CValuesRef<*>?): Int = memScoped { Unadvise(EventSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b6a65a5u, 0x6af3u, 0x46c2u, 0xb6ea56cd1f80df71uL)
    }
}

interface ITextInputPanelImpl {
    fun get_AttachedEditWindow(AttachedEditWindow: COpaquePointer?): Int
    fun put_AttachedEditWindow(AttachedEditWindow: COpaquePointer?): Int
    fun get_CurrentInteractionMode(CurrentInteractionMode: COpaquePointer?): Int
    fun get_DefaultInPlaceState(State: COpaquePointer?): Int
    fun put_DefaultInPlaceState(State: Int): Int
    fun get_CurrentInPlaceState(State: COpaquePointer?): Int
    fun get_DefaultInputArea(Area: COpaquePointer?): Int
    fun put_DefaultInputArea(Area: Int): Int
    fun get_CurrentInputArea(Area: COpaquePointer?): Int
    fun get_CurrentCorrectionMode(Mode: COpaquePointer?): Int
    fun get_PreferredInPlaceDirection(Direction: COpaquePointer?): Int
    fun put_PreferredInPlaceDirection(Direction: Int): Int
    fun get_ExpandPostInsertionCorrection(Expand: COpaquePointer?): Int
    fun put_ExpandPostInsertionCorrection(Expand: Int): Int
    fun get_InPlaceVisibleOnFocus(Visible: COpaquePointer?): Int
    fun put_InPlaceVisibleOnFocus(Visible: Int): Int
    fun get_InPlaceBoundingRectangle(BoundingRectangle: COpaquePointer?): Int
    fun get_PopUpCorrectionHeight(Height: COpaquePointer?): Int
    fun get_PopDownCorrectionHeight(Height: COpaquePointer?): Int
    fun CommitPendingInput(): Int
    fun SetInPlaceVisibility(Visible: Int): Int
    fun SetInPlacePosition(xPosition: Int, yPosition: Int, position: Int): Int
    fun SetInPlaceHoverTargetPosition(xPosition: Int, yPosition: Int): Int
    fun Advise(EventSink: COpaquePointer?, EventMask: UInt): Int
    fun Unadvise(EventSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b6a65a5u, 0x6af3u, 0x46c2u, 0xb6ea56cd1f80df71uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b6a65a5u, 0x6af3u, 0x46c2u, 0xb6ea56cd1f80df71uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_AttachedEditWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).put_AttachedEditWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_CurrentInteractionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_DefaultInPlaceState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextInputPanelImpl).put_DefaultInPlaceState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_CurrentInPlaceState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_DefaultInputArea(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextInputPanelImpl).put_DefaultInputArea(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_CurrentInputArea(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_CurrentCorrectionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_PreferredInPlaceDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextInputPanelImpl).put_PreferredInPlaceDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_ExpandPostInsertionCorrection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextInputPanelImpl).put_ExpandPostInsertionCorrection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_InPlaceVisibleOnFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextInputPanelImpl).put_InPlaceVisibleOnFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_InPlaceBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_PopUpCorrectionHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).get_PopDownCorrectionHeight(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).CommitPendingInput() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextInputPanelImpl).SetInPlaceVisibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextInputPanelImpl).SetInPlacePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelImpl).SetInPlaceHoverTargetPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITextInputPanelImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelImpl).Unadvise(a0) } },
            ))
        }
    }
}

private fun abiITextInputPanelEventSink_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_5(self: COpaquePointer?, a0: CValue<platform.windows.RECT>, a1: CValue<platform.windows.RECT>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>()), byValue(a1.getPointer(this), sizeOf<platform.windows.RECT>())) }

private fun abiITextInputPanelEventSink_6(self: COpaquePointer?, a0: CValue<platform.windows.RECT>, a1: CValue<platform.windows.RECT>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>()), byValue(a1.getPointer(this), sizeOf<platform.windows.RECT>())) }

private fun abiITextInputPanelEventSink_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_8(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_9(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_10(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_11(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_12(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextInputPanelEventSink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputPanelEventSink_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextInputPanelEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InPlaceStateChanging(oldInPlaceState: Int, newInPlaceState: Int): Int = checkHresult(abiITextInputPanelEventSink_3(ptr, oldInPlaceState, newInPlaceState))
    fun InPlaceStateChanged(oldInPlaceState: Int, newInPlaceState: Int): Int = checkHresult(abiITextInputPanelEventSink_4(ptr, oldInPlaceState, newInPlaceState))
    fun InPlaceSizeChanging(oldBoundingRectangle: CValue<platform.windows.RECT>, newBoundingRectangle: CValue<platform.windows.RECT>): Int = checkHresult(abiITextInputPanelEventSink_5(ptr, oldBoundingRectangle, newBoundingRectangle))
    fun InPlaceSizeChanged(oldBoundingRectangle: CValue<platform.windows.RECT>, newBoundingRectangle: CValue<platform.windows.RECT>): Int = checkHresult(abiITextInputPanelEventSink_6(ptr, oldBoundingRectangle, newBoundingRectangle))
    fun InputAreaChanging(oldInputArea: Int, newInputArea: Int): Int = checkHresult(abiITextInputPanelEventSink_7(ptr, oldInputArea, newInputArea))
    fun InputAreaChanged(oldInputArea: Int, newInputArea: Int): Int = checkHresult(abiITextInputPanelEventSink_8(ptr, oldInputArea, newInputArea))
    fun CorrectionModeChanging(oldCorrectionMode: Int, newCorrectionMode: Int): Int = checkHresult(abiITextInputPanelEventSink_9(ptr, oldCorrectionMode, newCorrectionMode))
    fun CorrectionModeChanged(oldCorrectionMode: Int, newCorrectionMode: Int): Int = checkHresult(abiITextInputPanelEventSink_10(ptr, oldCorrectionMode, newCorrectionMode))
    fun InPlaceVisibilityChanging(oldVisible: Int, newVisible: Int): Int = checkHresult(abiITextInputPanelEventSink_11(ptr, oldVisible, newVisible))
    fun InPlaceVisibilityChanged(oldVisible: Int, newVisible: Int): Int = checkHresult(abiITextInputPanelEventSink_12(ptr, oldVisible, newVisible))
    fun TextInserting(Ink: CPointer<*>?): Int = checkHresult(abiITextInputPanelEventSink_13(ptr, Ink))
    fun TextInserting(Ink: CValuesRef<*>?): Int = memScoped { TextInserting(Ink?.getPointer(this)) }
    fun TextInserted(Ink: CPointer<*>?): Int = checkHresult(abiITextInputPanelEventSink_14(ptr, Ink))
    fun TextInserted(Ink: CValuesRef<*>?): Int = memScoped { TextInserted(Ink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27560408u, 0x8e64u, 0x4fe1u, 0x804e421201584b31uL)
    }
}

interface ITextInputPanelEventSinkImpl {
    fun InPlaceStateChanging(oldInPlaceState: Int, newInPlaceState: Int): Int
    fun InPlaceStateChanged(oldInPlaceState: Int, newInPlaceState: Int): Int
    fun InputAreaChanging(oldInputArea: Int, newInputArea: Int): Int
    fun InputAreaChanged(oldInputArea: Int, newInputArea: Int): Int
    fun CorrectionModeChanging(oldCorrectionMode: Int, newCorrectionMode: Int): Int
    fun CorrectionModeChanged(oldCorrectionMode: Int, newCorrectionMode: Int): Int
    fun InPlaceVisibilityChanging(oldVisible: Int, newVisible: Int): Int
    fun InPlaceVisibilityChanged(oldVisible: Int, newVisible: Int): Int
    fun TextInserting(Ink: COpaquePointer?): Int
    fun TextInserted(Ink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27560408u, 0x8e64u, 0x4fe1u, 0x804e421201584b31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27560408u, 0x8e64u, 0x4fe1u, 0x804e421201584b31uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).InPlaceStateChanging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).InPlaceStateChanged(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).InputAreaChanging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).InputAreaChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).CorrectionModeChanging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).CorrectionModeChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).InPlaceVisibilityChanging(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextInputPanelEventSinkImpl).InPlaceVisibilityChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelEventSinkImpl).TextInserting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelEventSinkImpl).TextInserted(a0) } },
            ))
        }
    }
}

private fun abiITextInputPanelRunInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextInputPanelRunInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsTipRunning(pfRunning: CPointer<*>?): Int = checkHresult(abiITextInputPanelRunInfo_3(ptr, pfRunning))
    fun IsTipRunning(pfRunning: CValuesRef<*>?): Int = memScoped { IsTipRunning(pfRunning?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f424568u, 0x1920u, 0x48ccu, 0x9811a993cbf5adbauL)
    }
}

interface ITextInputPanelRunInfoImpl {
    fun IsTipRunning(pfRunning: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f424568u, 0x1920u, 0x48ccu, 0x9811a993cbf5adbauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f424568u, 0x1920u, 0x48ccu, 0x9811a993cbf5adbauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextInputPanelRunInfoImpl).IsTipRunning(a0) } },
            ))
        }
    }
}

private fun abiITipAutoCompleteClient_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITipAutoCompleteClient_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITipAutoCompleteClient_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITipAutoCompleteClient_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITipAutoCompleteClient_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITipAutoCompleteClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseProvider(hWndField: CPointer<*>?, pIProvider: CPointer<*>?): Int = checkHresult(abiITipAutoCompleteClient_3(ptr, hWndField, pIProvider))
    fun AdviseProvider(hWndField: CValuesRef<*>?, pIProvider: CValuesRef<*>?): Int = memScoped { AdviseProvider(hWndField?.getPointer(this), pIProvider?.getPointer(this)) }
    fun UnadviseProvider(hWndField: CPointer<*>?, pIProvider: CPointer<*>?): Int = checkHresult(abiITipAutoCompleteClient_4(ptr, hWndField, pIProvider))
    fun UnadviseProvider(hWndField: CValuesRef<*>?, pIProvider: CValuesRef<*>?): Int = memScoped { UnadviseProvider(hWndField?.getPointer(this), pIProvider?.getPointer(this)) }
    fun UserSelection(): Int = checkHresult(abiITipAutoCompleteClient_5(ptr))
    fun PreferredRects(prcACList: CPointer<*>?, prcField: CPointer<*>?, prcModifiedACList: CPointer<*>?, pfShownAboveTip: CPointer<*>?): Int = checkHresult(abiITipAutoCompleteClient_6(ptr, prcACList, prcField, prcModifiedACList, pfShownAboveTip))
    fun PreferredRects(prcACList: CValuesRef<*>?, prcField: CValuesRef<*>?, prcModifiedACList: CValuesRef<*>?, pfShownAboveTip: CValuesRef<*>?): Int = memScoped { PreferredRects(prcACList?.getPointer(this), prcField?.getPointer(this), prcModifiedACList?.getPointer(this), pfShownAboveTip?.getPointer(this)) }
    fun RequestShowUI(hWndList: CPointer<*>?, pfAllowShowing: CPointer<*>?): Int = checkHresult(abiITipAutoCompleteClient_7(ptr, hWndList, pfAllowShowing))
    fun RequestShowUI(hWndList: CValuesRef<*>?, pfAllowShowing: CValuesRef<*>?): Int = memScoped { RequestShowUI(hWndList?.getPointer(this), pfAllowShowing?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e078e03u, 0x8265u, 0x4bbeu, 0x9487d242edbef910uL)
    }
}

interface ITipAutoCompleteClientImpl {
    fun AdviseProvider(hWndField: COpaquePointer?, pIProvider: COpaquePointer?): Int
    fun UnadviseProvider(hWndField: COpaquePointer?, pIProvider: COpaquePointer?): Int
    fun UserSelection(): Int
    fun PreferredRects(prcACList: COpaquePointer?, prcField: COpaquePointer?, prcModifiedACList: COpaquePointer?, pfShownAboveTip: COpaquePointer?): Int
    fun RequestShowUI(hWndList: COpaquePointer?, pfAllowShowing: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e078e03u, 0x8265u, 0x4bbeu, 0x9487d242edbef910uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e078e03u, 0x8265u, 0x4bbeu, 0x9487d242edbef910uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITipAutoCompleteClientImpl).AdviseProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITipAutoCompleteClientImpl).UnadviseProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITipAutoCompleteClientImpl).UserSelection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITipAutoCompleteClientImpl).PreferredRects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITipAutoCompleteClientImpl).RequestShowUI(a0, a1) } },
            ))
        }
    }
}

private fun abiITipAutoCompleteProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITipAutoCompleteProvider_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITipAutoCompleteProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UpdatePendingText(bstrPendingText: CPointer<*>?): Int = checkHresult(abiITipAutoCompleteProvider_3(ptr, bstrPendingText))
    fun UpdatePendingText(bstrPendingText: CValuesRef<*>?): Int = memScoped { UpdatePendingText(bstrPendingText?.getPointer(this)) }
    fun Show(fShow: Int): Int = checkHresult(abiITipAutoCompleteProvider_4(ptr, fShow))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c6cf46du, 0x8404u, 0x46b9u, 0xad33f5b6036d4007uL)
    }
}

interface ITipAutoCompleteProviderImpl {
    fun UpdatePendingText(bstrPendingText: COpaquePointer?): Int
    fun Show(fShow: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c6cf46du, 0x8404u, 0x46b9u, 0xad33f5b6036d4007uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c6cf46du, 0x8404u, 0x46b9u, 0xad33f5b6036d4007uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITipAutoCompleteProviderImpl).UpdatePendingText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITipAutoCompleteProviderImpl).Show(a0) } },
            ))
        }
    }
}

typealias InPlaceDirection = Int

const val InPlaceDirection_Auto: Int = 0

const val InPlaceDirection_Bottom: Int = 1

const val InPlaceDirection_Top: Int = 2

typealias InPlaceState = Int

const val InPlaceState_Auto: Int = 0

const val InPlaceState_HoverTarget: Int = 1

const val InPlaceState_Expanded: Int = 2

val Ink: CValue<GUID> get() = guidOf(0x13de4a42u, 0x8d21u, 0x4c8eu, 0xbf9c8f69cb068fcauL)

typealias InkApplicationGesture = Int

const val IAG_AllGestures: Int = 0

const val IAG_NoGesture: Int = 61440

const val IAG_Scratchout: Int = 61441

const val IAG_Triangle: Int = 61442

const val IAG_Square: Int = 61443

const val IAG_Star: Int = 61444

const val IAG_Check: Int = 61445

const val IAG_Curlicue: Int = 61456

const val IAG_DoubleCurlicue: Int = 61457

const val IAG_Circle: Int = 61472

const val IAG_DoubleCircle: Int = 61473

const val IAG_SemiCircleLeft: Int = 61480

const val IAG_SemiCircleRight: Int = 61481

const val IAG_ChevronUp: Int = 61488

const val IAG_ChevronDown: Int = 61489

const val IAG_ChevronLeft: Int = 61490

const val IAG_ChevronRight: Int = 61491

const val IAG_ArrowUp: Int = 61496

const val IAG_ArrowDown: Int = 61497

const val IAG_ArrowLeft: Int = 61498

const val IAG_ArrowRight: Int = 61499

const val IAG_Up: Int = 61528

const val IAG_Down: Int = 61529

const val IAG_Left: Int = 61530

const val IAG_Right: Int = 61531

const val IAG_UpDown: Int = 61536

const val IAG_DownUp: Int = 61537

const val IAG_LeftRight: Int = 61538

const val IAG_RightLeft: Int = 61539

const val IAG_UpLeftLong: Int = 61540

const val IAG_UpRightLong: Int = 61541

const val IAG_DownLeftLong: Int = 61542

const val IAG_DownRightLong: Int = 61543

const val IAG_UpLeft: Int = 61544

const val IAG_UpRight: Int = 61545

const val IAG_DownLeft: Int = 61546

const val IAG_DownRight: Int = 61547

const val IAG_LeftUp: Int = 61548

const val IAG_LeftDown: Int = 61549

const val IAG_RightUp: Int = 61550

const val IAG_RightDown: Int = 61551

const val IAG_Exclamation: Int = 61604

const val IAG_Tap: Int = 61680

const val IAG_DoubleTap: Int = 61681

typealias InkBoundingBoxMode = Int

const val IBBM_Default: Int = 0

const val IBBM_NoCurveFit: Int = 1

const val IBBM_CurveFit: Int = 2

const val IBBM_PointsOnly: Int = 3

const val IBBM_Union: Int = 4

typealias InkClipboardFormats = Int

const val ICF_None: Int = 0

const val ICF_InkSerializedFormat: Int = 1

const val ICF_SketchInk: Int = 2

const val ICF_TextInk: Int = 6

const val ICF_EnhancedMetafile: Int = 8

const val ICF_Metafile: Int = 32

const val ICF_Bitmap: Int = 64

const val ICF_PasteMask: Int = 7

const val ICF_CopyMask: Int = 127

const val ICF_Default: Int = 127

typealias InkClipboardModes = Int

const val ICB_Copy: Int = 0

const val ICB_Cut: Int = 1

const val ICB_ExtractOnly: Int = 48

const val ICB_DelayedCopy: Int = 32

const val ICB_Default: Int = 0

typealias InkCollectionMode = Int

const val ICM_InkOnly: Int = 0

const val ICM_GestureOnly: Int = 1

const val ICM_InkAndGesture: Int = 2

val InkCollector: CValue<GUID> get() = guidOf(0x43fb1553u, 0xad74u, 0x4ee8u, 0x88e43e6daac915dbuL)

typealias InkCollectorEventInterest = Int

const val ICEI_DefaultEvents: Int = -1

const val ICEI_CursorDown: Int = 0

const val ICEI_Stroke: Int = 1

const val ICEI_NewPackets: Int = 2

const val ICEI_NewInAirPackets: Int = 3

const val ICEI_CursorButtonDown: Int = 4

const val ICEI_CursorButtonUp: Int = 5

const val ICEI_CursorInRange: Int = 6

const val ICEI_CursorOutOfRange: Int = 7

const val ICEI_SystemGesture: Int = 8

const val ICEI_TabletAdded: Int = 9

const val ICEI_TabletRemoved: Int = 10

const val ICEI_MouseDown: Int = 11

const val ICEI_MouseMove: Int = 12

const val ICEI_MouseUp: Int = 13

const val ICEI_MouseWheel: Int = 14

const val ICEI_DblClick: Int = 15

const val ICEI_AllEvents: Int = 16

typealias InkCursorButtonState = Int

const val ICBS_Unavailable: Int = 0

const val ICBS_Up: Int = 1

const val ICBS_Down: Int = 2

val InkDisp: CValue<GUID> get() = guidOf(0x937c1a34u, 0x151du, 0x4610u, 0x9ca6a8cc9bdb5d83uL)

typealias InkDisplayMode = Int

const val IDM_Ink: Int = 0

const val IDM_Text: Int = 1

val InkDivider: CValue<GUID> get() = guidOf(0x8854f6a0u, 0x4683u, 0x4ae7u, 0x9191752fe64612c3uL)

typealias InkDivisionType = Int

const val IDT_Segment: Int = 0

const val IDT_Line: Int = 1

const val IDT_Paragraph: Int = 2

const val IDT_Drawing: Int = 3

val InkDrawingAttributes: CValue<GUID> get() = guidOf(0xd8bf32a2u, 0x5a5u, 0x44c3u, 0xb3aa5e80ac7d2576uL)

val InkEdit: CValue<GUID> get() = guidOf(0xe5ca59f5u, 0x57c4u, 0x4dd8u, 0x9bd61deeedd27af4uL)

typealias InkEditStatus = Int

const val IES_Idle: Int = 0

const val IES_Collecting: Int = 1

const val IES_Recognizing: Int = 2

typealias InkExtractFlags = Int

const val IEF_CopyFromOriginal: Int = 0

const val IEF_RemoveFromOriginal: Int = 1

const val IEF_Default: Int = 1

typealias InkInsertMode = Int

const val IEM_InsertText: Int = 0

const val IEM_InsertInk: Int = 1

typealias InkMode = Int

const val IEM_Disabled: Int = 0

const val IEM_Ink: Int = 1

const val IEM_InkAndGesture: Int = 2

typealias InkMouseButton = Int

const val IMF_Left: Int = 1

const val IMF_Right: Int = 2

const val IMF_Middle: Int = 4

typealias InkMousePointer = Int

const val IMP_Default: Int = 0

const val IMP_Arrow: Int = 1

const val IMP_Crosshair: Int = 2

const val IMP_Ibeam: Int = 3

const val IMP_SizeNESW: Int = 4

const val IMP_SizeNS: Int = 5

const val IMP_SizeNWSE: Int = 6

const val IMP_SizeWE: Int = 7

const val IMP_UpArrow: Int = 8

const val IMP_Hourglass: Int = 9

const val IMP_NoDrop: Int = 10

const val IMP_ArrowHourglass: Int = 11

const val IMP_ArrowQuestion: Int = 12

const val IMP_SizeAll: Int = 13

const val IMP_Hand: Int = 14

const val IMP_Custom: Int = 99

val InkOverlay: CValue<GUID> get() = guidOf(0x65d00646u, 0xcde3u, 0x4a88u, 0x91636769f0f1a97duL)

typealias InkOverlayAttachMode = Int

const val IOAM_Behind: Int = 0

const val IOAM_InFront: Int = 1

typealias InkOverlayEditingMode = Int

const val IOEM_Ink: Int = 0

const val IOEM_Delete: Int = 1

const val IOEM_Select: Int = 2

typealias InkOverlayEraserMode = Int

const val IOERM_StrokeErase: Int = 0

const val IOERM_PointErase: Int = 1

typealias InkPenTip = Int

const val IPT_Ball: Int = 0

const val IPT_Rectangle: Int = 1

typealias InkPersistenceCompressionMode = Int

const val IPCM_Default: Int = 0

const val IPCM_MaximumCompression: Int = 1

const val IPCM_NoCompression: Int = 2

typealias InkPersistenceFormat = Int

const val IPF_InkSerializedFormat: Int = 0

const val IPF_Base64InkSerializedFormat: Int = 1

const val IPF_GIF: Int = 2

const val IPF_Base64GIF: Int = 3

val InkPicture: CValue<GUID> get() = guidOf(0x4a1e553u, 0xfe36u, 0x4fdeu, 0x865e344194e69424uL)

typealias InkPictureSizeMode = Int

const val IPSM_AutoSize: Int = 0

const val IPSM_CenterImage: Int = 1

const val IPSM_Normal: Int = 2

const val IPSM_StretchImage: Int = 3

typealias InkRasterOperation = Int

const val IRO_Black: Int = 1

const val IRO_NotMergePen: Int = 2

const val IRO_MaskNotPen: Int = 3

const val IRO_NotCopyPen: Int = 4

const val IRO_MaskPenNot: Int = 5

const val IRO_Not: Int = 6

const val IRO_XOrPen: Int = 7

const val IRO_NotMaskPen: Int = 8

const val IRO_MaskPen: Int = 9

const val IRO_NotXOrPen: Int = 10

const val IRO_NoOperation: Int = 11

const val IRO_MergeNotPen: Int = 12

const val IRO_CopyPen: Int = 13

const val IRO_MergePenNot: Int = 14

const val IRO_MergePen: Int = 15

const val IRO_White: Int = 16

class InkRecoGuide(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val rectWritingBox: platform.windows.RECT get() = memberAt(0L)
    val rectDrawnBox: platform.windows.RECT get() = memberAt(16L)
    var cRows: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cColumns: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var midline: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

typealias InkRecognitionAlternatesSelection = Int

const val IRAS_Start: Int = 0

const val IRAS_DefaultCount: Int = 10

const val IRAS_All: Int = -1

typealias InkRecognitionConfidence = Int

const val IRC_Strong: Int = 0

const val IRC_Intermediate: Int = 1

const val IRC_Poor: Int = 2

typealias InkRecognitionModes = Int

const val IRM_None: Int = 0

const val IRM_WordModeOnly: Int = 1

const val IRM_Coerce: Int = 2

const val IRM_TopInkBreaksOnly: Int = 4

const val IRM_PrefixOk: Int = 8

const val IRM_LineMode: Int = 16

const val IRM_DisablePersonalization: Int = 32

const val IRM_AutoSpace: Int = 64

const val IRM_Max: Int = 128

typealias InkRecognitionStatus = Int

const val IRS_NoError: Int = 0

const val IRS_Interrupted: Int = 1

const val IRS_ProcessFailed: Int = 2

const val IRS_InkAddedFailed: Int = 4

const val IRS_SetAutoCompletionModeFailed: Int = 8

const val IRS_SetStrokesFailed: Int = 16

const val IRS_SetGuideFailed: Int = 32

const val IRS_SetFlagsFailed: Int = 64

const val IRS_SetFactoidFailed: Int = 128

const val IRS_SetPrefixSuffixFailed: Int = 256

const val IRS_SetWordListFailed: Int = 512

typealias InkRecognizerCapabilities = Int

const val IRC_DontCare: Int = 1

const val IRC_Object: Int = 2

const val IRC_FreeInput: Int = 4

const val IRC_LinedInput: Int = 8

const val IRC_BoxedInput: Int = 16

const val IRC_CharacterAutoCompletionInput: Int = 32

const val IRC_RightAndDown: Int = 64

const val IRC_LeftAndDown: Int = 128

const val IRC_DownAndLeft: Int = 256

const val IRC_DownAndRight: Int = 512

const val IRC_ArbitraryAngle: Int = 1024

const val IRC_Lattice: Int = 2048

const val IRC_AdviseInkChange: Int = 4096

const val IRC_StrokeReorder: Int = 8192

const val IRC_Personalizable: Int = 16384

const val IRC_PrefersArbitraryAngle: Int = 32768

const val IRC_PrefersParagraphBreaking: Int = 65536

const val IRC_PrefersSegmentation: Int = 131072

const val IRC_Cursive: Int = 262144

const val IRC_TextPrediction: Int = 524288

const val IRC_Alpha: Int = 1048576

const val IRC_Beta: Int = 2097152

typealias InkRecognizerCharacterAutoCompletionMode = Int

const val IRCACM_Full: Int = 0

const val IRCACM_Prefix: Int = 1

const val IRCACM_Random: Int = 2

val InkRecognizerContext: CValue<GUID> get() = guidOf(0xaac46a37u, 0x9229u, 0x4fc0u, 0x8cce4497569bf4d1uL)

val InkRecognizerGuide: CValue<GUID> get() = guidOf(0x8770d941u, 0xa63au, 0x4671u, 0xa3752855a18eba73uL)

val InkRecognizers: CValue<GUID> get() = guidOf(0x9fd4e808u, 0xf6e6u, 0x4e65u, 0x98d3aa39054c1255uL)

val InkRectangle: CValue<GUID> get() = guidOf(0x43b07326u, 0xaae0u, 0x4b62u, 0xa83d5fd768b7353cuL)

val InkRenderer: CValue<GUID> get() = guidOf(0x9c1cc6e4u, 0xd7ebu, 0x4eebu, 0x909115a7c8791ed9uL)

typealias InkSelectionConstants = Int

const val ISC_FirstElement: Int = 0

const val ISC_AllElements: Int = -1

typealias InkShiftKeyModifierFlags = Int

const val IKM_Shift: Int = 1

const val IKM_Control: Int = 2

const val IKM_Alt: Int = 4

val InkStrokes: CValue<GUID> get() = guidOf(0x48f491bcu, 0x240eu, 0x4860u, 0xb079a1e94d3d2c86uL)

typealias InkSystemGesture = Int

const val ISG_Tap: Int = 16

const val ISG_DoubleTap: Int = 17

const val ISG_RightTap: Int = 18

const val ISG_Drag: Int = 19

const val ISG_RightDrag: Int = 20

const val ISG_HoldEnter: Int = 21

const val ISG_HoldLeave: Int = 22

const val ISG_HoverEnter: Int = 23

const val ISG_HoverLeave: Int = 24

const val ISG_Flick: Int = 31

val InkTablets: CValue<GUID> get() = guidOf(0x6e4fcb12u, 0x510au, 0x4d40u, 0x93041da10ae9147cuL)

val InkTransform: CValue<GUID> get() = guidOf(0xe3d5d93cu, 0x1663u, 0x4a78u, 0xa1a722375dfebaeeuL)

val InkWordList: CValue<GUID> get() = guidOf(0x9de85094u, 0xf71fu, 0x44f1u, 0x847115a2fa76fcf3uL)

typealias InteractionMode = Int

const val InteractionMode_InPlace: Int = 0

const val InteractionMode_Floating: Int = 1

const val InteractionMode_DockedTop: Int = 2

const val InteractionMode_DockedBottom: Int = 3

typealias KEYMODIFIER = Int

const val KEYMODIFIER_CONTROL: Int = 1

const val KEYMODIFIER_MENU: Int = 2

const val KEYMODIFIER_SHIFT: Int = 4

const val KEYMODIFIER_WIN: Int = 8

const val KEYMODIFIER_ALTGR: Int = 16

const val KEYMODIFIER_EXT: Int = 32

class LATTICE_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val lsBaseline: LINE_SEGMENT get() = memberAt(0L)
    var iMidlineOffset: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
}

typealias LINE_METRICS = Int

const val LM_BASELINE: Int = 0

const val LM_MIDLINE: Int = 1

const val LM_ASCENDER: Int = 2

const val LM_DESCENDER: Int = 3

class LINE_SEGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val PtA: platform.windows.POINT get() = memberAt(0L)
    val PtB: platform.windows.POINT get() = memberAt(8L)
}

typealias MICUIELEMENT = Int

const val MICUIELEMENT_BUTTON_WRITE: Int = 1

const val MICUIELEMENT_BUTTON_ERASE: Int = 2

const val MICUIELEMENT_BUTTON_CORRECT: Int = 4

const val MICUIELEMENT_BUTTON_CLEAR: Int = 8

const val MICUIELEMENT_BUTTON_UNDO: Int = 16

const val MICUIELEMENT_BUTTON_REDO: Int = 32

const val MICUIELEMENT_BUTTON_INSERT: Int = 64

const val MICUIELEMENT_BUTTON_CANCEL: Int = 128

const val MICUIELEMENT_INKPANEL_BACKGROUND: Int = 256

const val MICUIELEMENT_RESULTPANEL_BACKGROUND: Int = 512

typealias MICUIELEMENTSTATE = Int

const val MICUIELEMENTSTATE_NORMAL: Int = 1

const val MICUIELEMENTSTATE_HOT: Int = 2

const val MICUIELEMENTSTATE_PRESSED: Int = 3

const val MICUIELEMENTSTATE_DISABLED: Int = 4

val MathInputControl: CValue<GUID> get() = guidOf(0xc561816cu, 0x14d8u, 0x4090u, 0x830c98d994b21c7buL)

typealias MouseButton = Int

const val NO_BUTTON: Int = 0

const val LEFT_BUTTON: Int = 1

const val RIGHT_BUTTON: Int = 2

const val MIDDLE_BUTTON: Int = 4

class PACKET_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbPacketSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cPacketProperties: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pPacketProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cButtons: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pguidButtons: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PACKET_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val guid: GUID get() = memberAt(0L)
    val PropertyMetrics: PROPERTY_METRICS get() = memberAt(16L)
}

class PROPERTY_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var nLogicalMin: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var nLogicalMax: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Units: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fResolution: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias PROPERTY_UNITS = Int

const val PROPERTY_UNITS_DEFAULT: Int = 0

const val PROPERTY_UNITS_INCHES: Int = 1

const val PROPERTY_UNITS_CENTIMETERS: Int = 2

const val PROPERTY_UNITS_DEGREES: Int = 3

const val PROPERTY_UNITS_RADIANS: Int = 4

const val PROPERTY_UNITS_SECONDS: Int = 5

const val PROPERTY_UNITS_POUNDS: Int = 6

const val PROPERTY_UNITS_GRAMS: Int = 7

const val PROPERTY_UNITS_SILINEAR: Int = 8

const val PROPERTY_UNITS_SIROTATION: Int = 9

const val PROPERTY_UNITS_ENGLINEAR: Int = 10

const val PROPERTY_UNITS_ENGROTATION: Int = 11

const val PROPERTY_UNITS_SLUGS: Int = 12

const val PROPERTY_UNITS_KELVIN: Int = 13

const val PROPERTY_UNITS_FAHRENHEIT: Int = 14

const val PROPERTY_UNITS_AMPERE: Int = 15

const val PROPERTY_UNITS_CANDELA: Int = 16

typealias PanelInputArea = Int

const val PanelInputArea_Auto: Int = 0

const val PanelInputArea_Keyboard: Int = 1

const val PanelInputArea_WritingPad: Int = 2

const val PanelInputArea_CharacterPad: Int = 3

typealias PanelType = Int

const val PT_Default: Int = 0

const val PT_Inactive: Int = 1

const val PT_Handwriting: Int = 2

const val PT_Keyboard: Int = 3

val PenInputPanel: CValue<GUID> get() = guidOf(0xf744e496u, 0x1b5au, 0x489eu, 0x81dcfbd7ac6298a8uL)

val PenInputPanel_Internal: CValue<GUID> get() = guidOf(0x802b1fb9u, 0x56bu, 0x4720u, 0xb0cc80d23b71171euL)

class RECO_ATTRS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(324, 4)

    var dwRecoCapabilityFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val awcVendorName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val awcFriendlyName: CPointer<UShortVar> get() = arrayMemberAt(68L)
    val awLanguageId: CPointer<UShortVar> get() = arrayMemberAt(196L)
}

class RECO_GUIDE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var xOrigin: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var yOrigin: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cxBox: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cyBox: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cxBase: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cyBase: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cHorzBox: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cVertBox: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cyMid: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class RECO_LATTICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ulColumnCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pLatticeColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulPropertyCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pGuidProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulBestResultColumnCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pulBestResultColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pulBestResultIndexes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class RECO_LATTICE_COLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var key: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val cpProp: RECO_LATTICE_PROPERTIES get() = memberAt(8L)
    var cStrokes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pStrokes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cLatticeElements: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pLatticeElements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class RECO_LATTICE_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var score: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var type: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulNextColumn: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulStrokeNumber: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val epProp: RECO_LATTICE_PROPERTIES get() = memberAt(24L)
}

class RECO_LATTICE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cProperties: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var apProps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class RECO_LATTICE_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val guidProperty: GUID get() = memberAt(0L)
    var cbPropertyValue: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var pPropertyValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class RECO_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iwcBegin: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias RECO_TYPE = Int

const val RECO_TYPE_WSTRING: Int = 0

const val RECO_TYPE_WCHAR: Int = 1

val RealTimeStylus: CValue<GUID> get() = guidOf(0xe26b366du, 0xf998u, 0x43ceu, 0x836fcb6d904432b0uL)

typealias RealTimeStylusDataInterest = Int

const val RTSDI_AllData: Int = -1

const val RTSDI_None: Int = 0

const val RTSDI_Error: Int = 1

const val RTSDI_RealTimeStylusEnabled: Int = 2

const val RTSDI_RealTimeStylusDisabled: Int = 4

const val RTSDI_StylusNew: Int = 8

const val RTSDI_StylusInRange: Int = 16

const val RTSDI_InAirPackets: Int = 32

const val RTSDI_StylusOutOfRange: Int = 64

const val RTSDI_StylusDown: Int = 128

const val RTSDI_Packets: Int = 256

const val RTSDI_StylusUp: Int = 512

const val RTSDI_StylusButtonUp: Int = 1024

const val RTSDI_StylusButtonDown: Int = 2048

const val RTSDI_SystemEvents: Int = 4096

const val RTSDI_TabletAdded: Int = 8192

const val RTSDI_TabletRemoved: Int = 16384

const val RTSDI_CustomStylusDataAdded: Int = 32768

const val RTSDI_UpdateMapping: Int = 65536

const val RTSDI_DefaultEvents: Int = 37766

typealias RealTimeStylusLockType = Int

const val RTSLT_ObjLock: Int = 1

const val RTSLT_SyncEventLock: Int = 2

const val RTSLT_AsyncEventLock: Int = 4

const val RTSLT_ExcludeCallback: Int = 8

const val RTSLT_SyncObjLock: Int = 11

const val RTSLT_AsyncObjLock: Int = 13

typealias SCROLLDIRECTION = Int

const val SCROLLDIRECTION_UP: Int = 0

const val SCROLLDIRECTION_DOWN: Int = 1

class STROKE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iStrokeBegin: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iStrokeEnd: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SYSTEM_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var bModifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var wKey: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var xPos: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var yPos: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bCursorMode: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var dwButtonState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias ScrollBarsConstants = Int

const val rtfNone: Int = 0

const val rtfHorizontal: Int = 1

const val rtfVertical: Int = 2

const val rtfBoth: Int = 3

typealias SelAlignmentConstants = Int

const val rtfLeft: Int = 0

const val rtfRight: Int = 1

const val rtfCenter: Int = 2

typealias SelectionHitResult = Int

const val SHR_None: Int = 0

const val SHR_NW: Int = 1

const val SHR_SE: Int = 2

const val SHR_NE: Int = 3

const val SHR_SW: Int = 4

const val SHR_E: Int = 5

const val SHR_W: Int = 6

const val SHR_N: Int = 7

const val SHR_S: Int = 8

const val SHR_Selection: Int = 9

val SketchInk: CValue<GUID> get() = guidOf(0xf0291081u, 0xe87cu, 0x4e07u, 0x97daa0a03761e586uL)

val StrokeBuilder: CValue<GUID> get() = guidOf(0xe810cee7u, 0x6e51u, 0x4cb0u, 0xaa3a0b985b70daf7uL)

class StylusInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var tcid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bIsInvertedCursor: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias StylusQueue = Int

const val SyncStylusQueue: Int = 1

const val AsyncStylusQueueImmediate: Int = 2

const val AsyncStylusQueue: Int = 3

typealias TabletDeviceKind = Int

const val TDK_Mouse: Int = 0

const val TDK_Pen: Int = 1

const val TDK_Touch: Int = 2

typealias TabletHardwareCapabilities = Int

const val THWC_Integrated: Int = 1

const val THWC_CursorMustTouch: Int = 2

const val THWC_HardProximity: Int = 4

const val THWC_CursorsHavePhysicalIds: Int = 8

typealias TabletPropertyMetricUnit = Int

const val TPMU_Default: Int = 0

const val TPMU_Inches: Int = 1

const val TPMU_Centimeters: Int = 2

const val TPMU_Degrees: Int = 3

const val TPMU_Radians: Int = 4

const val TPMU_Seconds: Int = 5

const val TPMU_Pounds: Int = 6

const val TPMU_Grams: Int = 7

val TextInputPanel: CValue<GUID> get() = guidOf(0xf9b189d7u, 0x228bu, 0x4f2bu, 0x8650b97f59e02c8cuL)

val TipAutoCompleteClient: CValue<GUID> get() = guidOf(0x807c1e6cu, 0x1d00u, 0x453fu, 0xb920b61bb7cdd997uL)

typealias VisualState = Int

const val InPlace: Int = 0

const val Floating: Int = 1

const val DockedTop: Int = 2

const val DockedBottom: Int = 3

const val Closed: Int = 4

open class _IInkCollectorEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11a583f2u, 0x712du, 0x4feau, 0xabcfab4af38ea06buL)
    }
}

interface _IInkCollectorEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11a583f2u, 0x712du, 0x4feau, 0xabcfab4af38ea06buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11a583f2u, 0x712du, 0x4feau, 0xabcfab4af38ea06buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkCollectorEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkCollectorEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkCollectorEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkCollectorEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IInkEditEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3b0b797u, 0xa72eu, 0x46dbu, 0xa0d76c9eba8e9bbcuL)
    }
}

interface _IInkEditEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3b0b797u, 0xa72eu, 0x46dbu, 0xa0d76c9eba8e9bbcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3b0b797u, 0xa72eu, 0x46dbu, 0xa0d76c9eba8e9bbcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkEditEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkEditEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkEditEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkEditEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IInkEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x427b1865u, 0xca3fu, 0x479au, 0x83a90f420f2a0073uL)
    }
}

interface _IInkEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x427b1865u, 0xca3fu, 0x479au, 0x83a90f420f2a0073uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x427b1865u, 0xca3fu, 0x479au, 0x83a90f420f2a0073uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IInkOverlayEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31179b69u, 0xe563u, 0x489eu, 0xb16f712f1e8a0651uL)
    }
}

interface _IInkOverlayEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31179b69u, 0xe563u, 0x489eu, 0xb16f712f1e8a0651uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31179b69u, 0xe563u, 0x489eu, 0xb16f712f1e8a0651uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkOverlayEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkOverlayEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkOverlayEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkOverlayEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IInkPictureEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60ff4feeu, 0x22ffu, 0x4484u, 0xacc1d308d9cd7ea3uL)
    }
}

interface _IInkPictureEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60ff4feeu, 0x22ffu, 0x4484u, 0xacc1d308d9cd7ea3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60ff4feeu, 0x22ffu, 0x4484u, 0xacc1d308d9cd7ea3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkPictureEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkPictureEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkPictureEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkPictureEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IInkRecognitionEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17bce92fu, 0x2e21u, 0x47fdu, 0x9d333c6afbfd8c59uL)
    }
}

interface _IInkRecognitionEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17bce92fu, 0x2e21u, 0x47fdu, 0x9d333c6afbfd8c59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17bce92fu, 0x2e21u, 0x47fdu, 0x9d333c6afbfd8c59uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkRecognitionEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkRecognitionEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkRecognitionEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkRecognitionEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IInkStrokesEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf33053ecu, 0x5d25u, 0x430au, 0x928f76a6491dde15uL)
    }
}

interface _IInkStrokesEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf33053ecu, 0x5d25u, 0x430au, 0x928f76a6491dde15uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf33053ecu, 0x5d25u, 0x430au, 0x928f76a6491dde15uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IInkStrokesEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IInkStrokesEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IInkStrokesEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IInkStrokesEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IMathInputControlEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683336b5u, 0xa47du, 0x4358u, 0x96f9875a472ae70auL)
    }
}

interface _IMathInputControlEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x683336b5u, 0xa47du, 0x4358u, 0x96f9875a472ae70auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x683336b5u, 0xa47du, 0x4358u, 0x96f9875a472ae70auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IMathInputControlEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IMathInputControlEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IMathInputControlEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IMathInputControlEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _IPenInputPanelEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e489dau, 0x3719u, 0x439fu, 0x848fe7acbd820f17uL)
    }
}

interface _IPenInputPanelEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e489dau, 0x3719u, 0x439fu, 0x848fe7acbd820f17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7e489dau, 0x3719u, 0x439fu, 0x848fe7acbd820f17uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IPenInputPanelEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IPenInputPanelEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IPenInputPanelEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IPenInputPanelEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

