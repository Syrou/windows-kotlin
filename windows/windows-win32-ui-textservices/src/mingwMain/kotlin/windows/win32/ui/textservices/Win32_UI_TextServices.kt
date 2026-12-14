@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.textservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(3)

typealias ANCHOR_CHANGE_HISTORY_FLAGS = UInt

const val TS_CH_PRECEDING_DEL: UInt = 0x1u

const val TS_CH_FOLLOWING_DEL: UInt = 0x2u

val AccClientDocMgr: CValue<GUID> get() = guidOf(0xfc48cc30u, 0x4f3eu, 0x4fa1u, 0x803bad0e196a83b1uL)

val AccDictionary: CValue<GUID> get() = guidOf(0x6572ee16u, 0x5fe5u, 0x4331u, 0xbb6d76a49c56e423uL)

val AccServerDocMgr: CValue<GUID> get() = guidOf(0x6089a37eu, 0xeb8au, 0x482du, 0xbd6ff9f46904d16duL)

val AccStore: CValue<GUID> get() = guidOf(0x5440837fu, 0x4bffu, 0x4ae5u, 0xa1b17722ecc6332auL)

val GUID_PROP_TEXTOWNER: CValue<GUID> get() = guidOf(0xf1e2d520u, 0x969u, 0x11d3u, 0x8df000105a2799b5uL)

val GUID_PROP_ATTRIBUTE: CValue<GUID> get() = guidOf(0x34b45670u, 0x7526u, 0x11d2u, 0xa14700105a2799b5uL)

val GUID_PROP_LANGID: CValue<GUID> get() = guidOf(0x3280ce20u, 0x8032u, 0x11d2u, 0xb60300105a2799b5uL)

val GUID_PROP_READING: CValue<GUID> get() = guidOf(0x5463f7c0u, 0x8e31u, 0x11d2u, 0xbf4600105a2799b5uL)

val GUID_PROP_COMPOSING: CValue<GUID> get() = guidOf(0xe12ac060u, 0xaf15u, 0x11d2u, 0xafc500105a2799b5uL)

val GUID_PROP_TKB_ALTERNATES: CValue<GUID> get() = guidOf(0x70b2a803u, 0x968du, 0x462eu, 0xb93b2164c91517f7uL)

val GUID_SYSTEM_FUNCTIONPROVIDER: CValue<GUID> get() = guidOf(0x9a698bb0u, 0xf21u, 0x11d3u, 0x8df100105a2799b5uL)

val GUID_APP_FUNCTIONPROVIDER: CValue<GUID> get() = guidOf(0x4caef01eu, 0x12afu, 0x4b0eu, 0x9db1a6ec5b881208uL)

val GUID_TFCAT_CATEGORY_OF_TIP: CValue<GUID> get() = guidOf(0x534c48c1u, 0x607u, 0x4098u, 0xa5214fc899c73e90uL)

val GUID_TFCAT_TIP_KEYBOARD: CValue<GUID> get() = guidOf(0x34745c63u, 0xb2f0u, 0x4784u, 0x8b675e12c8701a31uL)

val GUID_TFCAT_TIP_SPEECH: CValue<GUID> get() = guidOf(0xb5a73cd1u, 0x8355u, 0x426bu, 0xa161259808f26b14uL)

val GUID_TFCAT_TIP_HANDWRITING: CValue<GUID> get() = guidOf(0x246ecb87u, 0xc2f2u, 0x4abeu, 0x905bc8b38add2c43uL)

val GUID_TFCAT_PROP_AUDIODATA: CValue<GUID> get() = guidOf(0x9b7be3a9u, 0xe8abu, 0x4d47u, 0xa8fe254fa423436duL)

val GUID_TFCAT_PROP_INKDATA: CValue<GUID> get() = guidOf(0x7c6a82aeu, 0xb0d7u, 0x4f14u, 0xa74514f28b009d61uL)

val GUID_COMPARTMENT_SAPI_AUDIO: CValue<GUID> get() = guidOf(0x51af2086u, 0xcc6bu, 0x457du, 0xb5aa8b19dc290ab4uL)

val GUID_COMPARTMENT_KEYBOARD_DISABLED: CValue<GUID> get() = guidOf(0x71a5b253u, 0x1951u, 0x466bu, 0x9fbc9c8808fa84f2uL)

val GUID_COMPARTMENT_KEYBOARD_OPENCLOSE: CValue<GUID> get() = guidOf(0x58273aadu, 0x1bbu, 0x4164u, 0x95c6755ba0b5162duL)

val GUID_COMPARTMENT_HANDWRITING_OPENCLOSE: CValue<GUID> get() = guidOf(0xf9ae2c6bu, 0x1866u, 0x4361u, 0xaf727aa30948890euL)

val GUID_COMPARTMENT_SPEECH_DISABLED: CValue<GUID> get() = guidOf(0x56c5c607u, 0x703u, 0x4e59u, 0x8e52cbc84e8bbe35uL)

val GUID_COMPARTMENT_SPEECH_OPENCLOSE: CValue<GUID> get() = guidOf(0x544d6a63u, 0xe2e8u, 0x4752u, 0xbbd1000960bca083uL)

val GUID_COMPARTMENT_SPEECH_GLOBALSTATE: CValue<GUID> get() = guidOf(0x2a54fe8eu, 0xd08u, 0x460cu, 0xa75d87035ff436c5uL)

val GUID_COMPARTMENT_CONVERSIONMODEBIAS: CValue<GUID> get() = guidOf(0x5497f516u, 0xee91u, 0x436eu, 0xb946aa2c05f1ac5buL)

val GUID_PROP_MODEBIAS: CValue<GUID> get() = guidOf(0x372e0716u, 0x974fu, 0x40acu, 0xa08808cdc92ebfbcuL)

val GUID_COMPARTMENT_KEYBOARD_INPUTMODE: CValue<GUID> get() = guidOf(0xb6592511u, 0xbceeu, 0x4122u, 0xa7c409f4b3fa4396uL)

val GUID_MODEBIAS_NONE: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val GUID_MODEBIAS_URLHISTORY: CValue<GUID> get() = guidOf(0x8b0e54d9u, 0x63f2u, 0x4c68u, 0x84d479aee7a59f09uL)

val GUID_MODEBIAS_FILENAME: CValue<GUID> get() = guidOf(0xd7f707feu, 0x44c6u, 0x4fcau, 0x8e7686ab50c7931buL)

val GUID_MODEBIAS_READING: CValue<GUID> get() = guidOf(0xe31643a3u, 0x6466u, 0x4cbfu, 0x8d8b0bd4d8545461uL)

val GUID_MODEBIAS_DATETIME: CValue<GUID> get() = guidOf(0xf2bdb372u, 0x7f61u, 0x4039u, 0x92ef1c35599f0222uL)

val GUID_MODEBIAS_NAME: CValue<GUID> get() = guidOf(0xfddc10f0u, 0xd239u, 0x49bfu, 0xb8fc5410caaa427euL)

val GUID_MODEBIAS_CONVERSATION: CValue<GUID> get() = guidOf(0xf4ec104u, 0x1790u, 0x443bu, 0x95f1e10f939d6546uL)

val GUID_MODEBIAS_NUMERIC: CValue<GUID> get() = guidOf(0x4021766cu, 0xe872u, 0x48fdu, 0x9cee4ec5c75e16c3uL)

val GUID_MODEBIAS_HIRAGANA: CValue<GUID> get() = guidOf(0xd73d316eu, 0x9b91u, 0x46f1u, 0xa28031597f52c694uL)

val GUID_MODEBIAS_KATAKANA: CValue<GUID> get() = guidOf(0x2e0eedddu, 0x3a1au, 0x499eu, 0x85433c7ee7949811uL)

val GUID_MODEBIAS_HANGUL: CValue<GUID> get() = guidOf(0x76ef0541u, 0x23b3u, 0x4d77u, 0xa074691801ccea17uL)

val GUID_MODEBIAS_CHINESE: CValue<GUID> get() = guidOf(0x7add26deu, 0x4328u, 0x489bu, 0x83ae6493750cad5cuL)

val GUID_MODEBIAS_HALFWIDTHKATAKANA: CValue<GUID> get() = guidOf(0x5f6b63u, 0x78d4u, 0x41ccu, 0x8859485ca821a795uL)

val GUID_MODEBIAS_FULLWIDTHALPHANUMERIC: CValue<GUID> get() = guidOf(0x81489fb8u, 0xb36au, 0x473du, 0x8146e4a2258b24aeuL)

val GUID_MODEBIAS_FULLWIDTHHANGUL: CValue<GUID> get() = guidOf(0xc01ae6c9u, 0x45b5u, 0x4fd0u, 0x9cb19f4cebc39feauL)

val GUID_TFCAT_PROPSTYLE_STATIC: CValue<GUID> get() = guidOf(0x565fb8d8u, 0x6bd4u, 0x4ca1u, 0xb2230f2ccb8f4f96uL)

val GUID_TFCAT_DISPLAYATTRIBUTEPROVIDER: CValue<GUID> get() = guidOf(0x46b8c80u, 0x1647u, 0x40f7u, 0x9b21b93b81aabc1buL)

val GUID_TFCAT_DISPLAYATTRIBUTEPROPERTY: CValue<GUID> get() = guidOf(0xb95f181bu, 0xea4cu, 0x4af1u, 0x80567c321abbb091uL)

val GUID_COMPARTMENT_SPEECH_UI_STATUS: CValue<GUID> get() = guidOf(0xd92016f0u, 0x9367u, 0x4fe7u, 0x9abfbc59dacbe0e3uL)

val GUID_COMPARTMENT_EMPTYCONTEXT: CValue<GUID> get() = guidOf(0xd7487dbfu, 0x804eu, 0x41c5u, 0x894dad96fd4eea13uL)

val GUID_COMPARTMENT_TIPUISTATUS: CValue<GUID> get() = guidOf(0x148ca3ecu, 0x366u, 0x401cu, 0x8d75ed978d85fbc9uL)

val GUID_COMPARTMENT_SPEECH_CFGMENU: CValue<GUID> get() = guidOf(0xfb6c5c2du, 0x4e83u, 0x4bb6u, 0x91a2e019bff6762duL)

val GUID_LBI_SAPILAYR_CFGMENUBUTTON: CValue<GUID> get() = guidOf(0xd02f24a1u, 0x942du, 0x422eu, 0x8d99b4f2addee999uL)

val GUID_TFCAT_TIPCAP_SECUREMODE: CValue<GUID> get() = guidOf(0x49d2f9ceu, 0x1f5eu, 0x11d7u, 0xa6d300065b84435cuL)

val GUID_TFCAT_TIPCAP_UIELEMENTENABLED: CValue<GUID> get() = guidOf(0x49d2f9cfu, 0x1f5eu, 0x11d7u, 0xa6d300065b84435cuL)

val GUID_TFCAT_TIPCAP_INPUTMODECOMPARTMENT: CValue<GUID> get() = guidOf(0xccf05dd7u, 0x4a87u, 0x11d7u, 0xa6e200065b84435cuL)

val GUID_TFCAT_TIPCAP_COMLESS: CValue<GUID> get() = guidOf(0x364215d9u, 0x75bcu, 0x11d7u, 0xa6ef00065b84435cuL)

val GUID_TFCAT_TIPCAP_WOW16: CValue<GUID> get() = guidOf(0x364215dau, 0x75bcu, 0x11d7u, 0xa6ef00065b84435cuL)

val GUID_TFCAT_TIPCAP_IMMERSIVESUPPORT: CValue<GUID> get() = guidOf(0x13a016dfu, 0x560bu, 0x46cdu, 0x947a4c3af1e0e35duL)

val GUID_TFCAT_TIPCAP_IMMERSIVEONLY: CValue<GUID> get() = guidOf(0x3a4259acu, 0x640du, 0x4ad4u, 0x89f71eb67e7c4ee8uL)

val GUID_TFCAT_TIPCAP_LOCALSERVER: CValue<GUID> get() = guidOf(0x74769ee9u, 0x4a66u, 0x4f9du, 0x90d6bf8b7c3eb461uL)

val GUID_TFCAT_TIPCAP_TSF3: CValue<GUID> get() = guidOf(0x7dcb4afu, 0x98deu, 0x4548u, 0xbef725bd45979a1fuL)

val GUID_TFCAT_TIPCAP_DUALMODE: CValue<GUID> get() = guidOf(0x3af314a2u, 0xd79fu, 0x4b1bu, 0x999215086d339b05uL)

val GUID_TFCAT_TIPCAP_SYSTRAYSUPPORT: CValue<GUID> get() = guidOf(0x25504fb4u, 0x7babu, 0x4bc1u, 0x9c69cf81890f0ef5uL)

val GUID_COMPARTMENT_KEYBOARD_INPUTMODE_CONVERSION: CValue<GUID> get() = guidOf(0xccf05dd8u, 0x4a87u, 0x11d7u, 0xa6e200065b84435cuL)

val GUID_COMPARTMENT_KEYBOARD_INPUTMODE_SENTENCE: CValue<GUID> get() = guidOf(0xccf05dd9u, 0x4a87u, 0x11d7u, 0xa6e200065b84435cuL)

val GUID_COMPARTMENT_TRANSITORYEXTENSION: CValue<GUID> get() = guidOf(0x8be347f5u, 0xc7a0u, 0x11d7u, 0xb40800065b84435cuL)

val GUID_COMPARTMENT_TRANSITORYEXTENSION_DOCUMENTMANAGER: CValue<GUID> get() = guidOf(0x8be347f7u, 0xc7a0u, 0x11d7u, 0xb40800065b84435cuL)

val GUID_COMPARTMENT_TRANSITORYEXTENSION_PARENT: CValue<GUID> get() = guidOf(0x8be347f8u, 0xc7a0u, 0x11d7u, 0xb40800065b84435cuL)

val GUID_COMPARTMENT_ENABLED_PROFILES_UPDATED: CValue<GUID> get() = guidOf(0x92c1fd48u, 0xa9aeu, 0x4a7cu, 0xbe084329e4723817uL)

val GUID_TFCAT_TRANSITORYEXTENSIONUI: CValue<GUID> get() = guidOf(0x6302de22u, 0xa5cfu, 0x4b02u, 0xbfe84d72b2bed3c6uL)

val GUID_LBI_INPUTMODE: CValue<GUID> get() = guidOf(0x2c77a81eu, 0x41ccu, 0x4178u, 0xa3a75f8a987568e6uL)

val CLSID_TF_ThreadMgr: CValue<GUID> get() = guidOf(0x529a9e6bu, 0x6587u, 0x4f23u, 0xab9e9c7d683e3c50uL)

val CLSID_TF_LangBarMgr: CValue<GUID> get() = guidOf(0xebb08c45u, 0x6c4au, 0x4fdcu, 0xae534eb8c4c7db8euL)

val CLSID_TF_DisplayAttributeMgr: CValue<GUID> get() = guidOf(0x3ce74de4u, 0x53d3u, 0x4d74u, 0x8b83431b3828ba53uL)

val CLSID_TF_CategoryMgr: CValue<GUID> get() = guidOf(0xa4b544a1u, 0x438du, 0x4b41u, 0x9325869523e2d6c7uL)

val CLSID_TF_InputProcessorProfiles: CValue<GUID> get() = guidOf(0x33c53a50u, 0xf456u, 0x4884u, 0xb04985fd643ecfeduL)

val CLSID_TF_LangBarItemMgr: CValue<GUID> get() = guidOf(0xb9931692u, 0xa2b3u, 0x4fabu, 0xbf339ec6f9fb96acuL)

val CLSID_TF_ClassicLangBar: CValue<GUID> get() = guidOf(0x3318360cu, 0x1afcu, 0x4d09u, 0xa86b9f9cb6dceb9cuL)

val CLSID_TF_TransitoryExtensionUIEntry: CValue<GUID> get() = guidOf(0xae6be008u, 0x7fbu, 0x400du, 0x8beb337a64f7051fuL)

val CLSID_TsfServices: CValue<GUID> get() = guidOf(0x39aedc00u, 0x6b60u, 0x46dbu, 0x8d313642be0e4373uL)

const val TF_DEFAULT_SELECTION: UInt = 0xffffffffu

const val TS_DEFAULT_SELECTION: UInt = 0xffffffffu

val GUID_TS_SERVICE_DATAOBJECT: CValue<GUID> get() = guidOf(0x6086fbb5u, 0xe225u, 0x46ceu, 0xa770c1bbd3e05d7buL)

val GUID_TS_SERVICE_ACCESSIBLE: CValue<GUID> get() = guidOf(0xf9786200u, 0xa5bfu, 0x4a0fu, 0x8c24fb16f5d1aabbuL)

val GUID_TS_SERVICE_ACTIVEX: CValue<GUID> get() = guidOf(0xea937a50u, 0xc9a6u, 0x4b7du, 0x894a49d99b784834uL)

const val TS_E_INVALIDPOS: Int = -2147220992

const val TS_E_NOLOCK: Int = -2147220991

const val TS_E_NOOBJECT: Int = -2147220990

const val TS_E_NOSERVICE: Int = -2147220989

const val TS_E_NOINTERFACE: Int = -2147220988

const val TS_E_NOSELECTION: Int = -2147220987

const val TS_E_NOLAYOUT: Int = -2147220986

const val TS_E_INVALIDPOINT: Int = -2147220985

const val TS_E_SYNCHRONOUS: Int = -2147220984

const val TS_E_READONLY: Int = -2147220983

const val TS_E_FORMAT: Int = -2147220982

const val TS_S_ASYNC: Int = 262912

const val TS_AS_TEXT_CHANGE: UInt = 0x1u

const val TS_AS_SEL_CHANGE: UInt = 0x2u

const val TS_AS_LAYOUT_CHANGE: UInt = 0x4u

const val TS_AS_ATTR_CHANGE: UInt = 0x8u

const val TS_AS_STATUS_CHANGE: UInt = 0x10u

const val TS_LF_SYNC: UInt = 0x1u

const val TS_SD_READONLY: UInt = 0x1u

const val TS_SD_LOADING: UInt = 0x2u

const val TS_SD_RESERVED: UInt = 0x4u

const val TS_SD_TKBAUTOCORRECTENABLE: UInt = 0x8u

const val TS_SD_TKBPREDICTIONENABLE: UInt = 0x10u

const val TS_SD_UIINTEGRATIONENABLE: UInt = 0x20u

const val TS_SD_INPUTPANEMANUALDISPLAYENABLE: UInt = 0x40u

const val TS_SD_EMBEDDEDHANDWRITINGVIEW_ENABLED: UInt = 0x80u

const val TS_SD_EMBEDDEDHANDWRITINGVIEW_VISIBLE: UInt = 0x100u

const val TS_SD_DISABLEWRITINGSUGGESTIONS: UInt = 0x200u

const val TS_SS_DISJOINTSEL: UInt = 0x1u

const val TS_SS_REGIONS: UInt = 0x2u

const val TS_SS_TRANSITORY: UInt = 0x4u

const val TS_SS_NOHIDDENTEXT: UInt = 0x8u

const val TS_SS_TKBAUTOCORRECTENABLE: UInt = 0x10u

const val TS_SS_TKBPREDICTIONENABLE: UInt = 0x20u

const val TS_SS_UWPCONTROL: UInt = 0x40u

const val TS_SS_MULTILINE: UInt = 0x80u

const val TS_IE_CORRECTION: UInt = 0x1u

const val TS_IE_COMPOSITION: UInt = 0x2u

const val TS_IAS_NOQUERY: UInt = 0x1u

const val TS_IAS_QUERYONLY: UInt = 0x2u

const val GXFPF_ROUND_NEAREST: UInt = 0x1u

const val GXFPF_NEAREST: UInt = 0x2u

const val TS_CHAR_EMBEDDED: UInt = 0xfffcu

const val TS_CHAR_REGION: UInt = 0x0u

const val TS_CHAR_REPLACEMENT: UInt = 0xfffdu

const val TS_ATTR_FIND_BACKWARDS: UInt = 0x1u

const val TS_ATTR_FIND_WANT_OFFSET: UInt = 0x2u

const val TS_ATTR_FIND_UPDATESTART: UInt = 0x4u

const val TS_ATTR_FIND_WANT_VALUE: UInt = 0x8u

const val TS_ATTR_FIND_WANT_END: UInt = 0x10u

const val TS_ATTR_FIND_HIDDEN: UInt = 0x20u

const val TS_VCOOKIE_NUL: UInt = 0xffffffffu

const val TS_SHIFT_COUNT_HIDDEN: UInt = 0x1u

const val TS_SHIFT_HALT_HIDDEN: UInt = 0x2u

const val TS_SHIFT_HALT_VISIBLE: UInt = 0x4u

const val TS_SHIFT_COUNT_ONLY: UInt = 0x8u

const val TS_GTA_HIDDEN: UInt = 0x1u

const val TS_GEA_HIDDEN: UInt = 0x1u

const val TF_E_LOCKED: Int = -2147220224

const val TF_E_STACKFULL: Int = -2147220223

const val TF_E_NOTOWNEDRANGE: Int = -2147220222

const val TF_E_NOPROVIDER: Int = -2147220221

const val TF_E_DISCONNECTED: Int = -2147220220

const val TF_E_INVALIDVIEW: Int = -2147220219

const val TF_E_ALREADY_EXISTS: Int = -2147220218

const val TF_E_RANGE_NOT_COVERED: Int = -2147220217

const val TF_E_COMPOSITION_REJECTED: Int = -2147220216

const val TF_E_EMPTYCONTEXT: Int = -2147220215

const val TF_E_INVALIDPOS: Int = -2147220992

const val TF_E_NOLOCK: Int = -2147220991

const val TF_E_NOOBJECT: Int = -2147220990

const val TF_E_NOSERVICE: Int = -2147220989

const val TF_E_NOINTERFACE: Int = -2147220988

const val TF_E_NOSELECTION: Int = -2147220987

const val TF_E_NOLAYOUT: Int = -2147220986

const val TF_E_INVALIDPOINT: Int = -2147220985

const val TF_E_SYNCHRONOUS: Int = -2147220984

const val TF_E_READONLY: Int = -2147220983

const val TF_E_FORMAT: Int = -2147220982

const val TF_S_ASYNC: Int = 262912

const val TF_RCM_COMLESS: UInt = 0x1u

const val TF_RCM_VKEY: UInt = 0x2u

const val TF_RCM_HINT_READING_LENGTH: UInt = 0x4u

const val TF_RCM_HINT_COLLISION: UInt = 0x8u

const val TKB_ALTERNATES_STANDARD: UInt = 0x1u

const val TKB_ALTERNATES_FOR_AUTOCORRECTION: UInt = 0x2u

const val TKB_ALTERNATES_FOR_PREDICTION: UInt = 0x3u

const val TKB_ALTERNATES_AUTOCORRECTION_APPLIED: UInt = 0x4u

const val TF_TMAE_NOACTIVATETIP: UInt = 0x1u

const val TF_TMAE_SECUREMODE: UInt = 0x2u

const val TF_TMAE_UIELEMENTENABLEDONLY: UInt = 0x4u

const val TF_TMAE_COMLESS: UInt = 0x8u

const val TF_TMAE_WOW16: UInt = 0x10u

const val TF_TMAE_NOACTIVATEKEYBOARDLAYOUT: UInt = 0x20u

const val TF_TMAE_CONSOLE: UInt = 0x40u

const val TF_TMF_NOACTIVATETIP: UInt = 0x1u

const val TF_TMF_SECUREMODE: UInt = 0x2u

const val TF_TMF_UIELEMENTENABLEDONLY: UInt = 0x4u

const val TF_TMF_COMLESS: UInt = 0x8u

const val TF_TMF_WOW16: UInt = 0x10u

const val TF_TMF_CONSOLE: UInt = 0x40u

const val TF_TMF_IMMERSIVEMODE: UInt = 0x40000000u

const val TF_TMF_ACTIVATED: UInt = 0x80000000u

const val TF_MOD_ALT: UInt = 0x1u

const val TF_MOD_CONTROL: UInt = 0x2u

const val TF_MOD_SHIFT: UInt = 0x4u

const val TF_MOD_RALT: UInt = 0x8u

const val TF_MOD_RCONTROL: UInt = 0x10u

const val TF_MOD_RSHIFT: UInt = 0x20u

const val TF_MOD_LALT: UInt = 0x40u

const val TF_MOD_LCONTROL: UInt = 0x80u

const val TF_MOD_LSHIFT: UInt = 0x100u

const val TF_MOD_ON_KEYUP: UInt = 0x200u

const val TF_MOD_IGNORE_ALL_MODIFIER: UInt = 0x400u

const val TF_US_HIDETIPUI: UInt = 0x1u

const val TF_DISABLE_SPEECH: UInt = 0x1u

const val TF_DISABLE_DICTATION: UInt = 0x2u

const val TF_DISABLE_COMMANDING: UInt = 0x4u

const val TF_PROCESS_ATOM: String = "_CTF_PROCESS_ATOM_"

const val TF_ENABLE_PROCESS_ATOM: String = "_CTF_ENABLE_PROCESS_ATOM_"

const val TF_CLUIE_DOCUMENTMGR: UInt = 0x1u

const val TF_CLUIE_COUNT: UInt = 0x2u

const val TF_CLUIE_SELECTION: UInt = 0x4u

const val TF_CLUIE_STRING: UInt = 0x8u

const val TF_CLUIE_PAGEINDEX: UInt = 0x10u

const val TF_CLUIE_CURRENTPAGE: UInt = 0x20u

const val TF_RIUIE_CONTEXT: UInt = 0x1u

const val TF_RIUIE_STRING: UInt = 0x2u

const val TF_RIUIE_MAXREADINGSTRINGLENGTH: UInt = 0x4u

const val TF_RIUIE_ERRORINDEX: UInt = 0x8u

const val TF_RIUIE_VERTICALORDER: UInt = 0x10u

const val TF_CONVERSIONMODE_ALPHANUMERIC: UInt = 0x0u

const val TF_CONVERSIONMODE_NATIVE: UInt = 0x1u

const val TF_CONVERSIONMODE_KATAKANA: UInt = 0x2u

const val TF_CONVERSIONMODE_FULLSHAPE: UInt = 0x8u

const val TF_CONVERSIONMODE_ROMAN: UInt = 0x10u

const val TF_CONVERSIONMODE_CHARCODE: UInt = 0x20u

const val TF_CONVERSIONMODE_SOFTKEYBOARD: UInt = 0x80u

const val TF_CONVERSIONMODE_NOCONVERSION: UInt = 0x100u

const val TF_CONVERSIONMODE_EUDC: UInt = 0x200u

const val TF_CONVERSIONMODE_SYMBOL: UInt = 0x400u

const val TF_CONVERSIONMODE_FIXED: UInt = 0x800u

const val TF_SENTENCEMODE_NONE: UInt = 0x0u

const val TF_SENTENCEMODE_PLAURALCLAUSE: UInt = 0x1u

const val TF_SENTENCEMODE_SINGLECONVERT: UInt = 0x2u

const val TF_SENTENCEMODE_AUTOMATIC: UInt = 0x4u

const val TF_SENTENCEMODE_PHRASEPREDICT: UInt = 0x8u

const val TF_SENTENCEMODE_CONVERSATION: UInt = 0x10u

const val TF_TRANSITORYEXTENSION_NONE: UInt = 0x0u

const val TF_TRANSITORYEXTENSION_FLOATING: UInt = 0x1u

const val TF_TRANSITORYEXTENSION_ATSELECTION: UInt = 0x2u

const val TF_PROFILETYPE_INPUTPROCESSOR: UInt = 0x1u

const val TF_PROFILETYPE_KEYBOARDLAYOUT: UInt = 0x2u

const val TF_RIP_FLAG_FREEUNUSEDLIBRARIES: UInt = 0x1u

const val TF_IPP_FLAG_ACTIVE: UInt = 0x1u

const val TF_IPP_FLAG_ENABLED: UInt = 0x2u

const val TF_IPP_FLAG_SUBSTITUTEDBYINPUTPROCESSOR: UInt = 0x4u

const val TF_IPP_CAPS_DISABLEONTRANSITORY: UInt = 0x1u

const val TF_IPP_CAPS_SECUREMODESUPPORT: UInt = 0x2u

const val TF_IPP_CAPS_UIELEMENTENABLED: UInt = 0x4u

const val TF_IPP_CAPS_COMLESSSUPPORT: UInt = 0x8u

const val TF_IPP_CAPS_WOW16SUPPORT: UInt = 0x10u

const val TF_IPP_CAPS_IMMERSIVESUPPORT: UInt = 0x10000u

const val TF_IPP_CAPS_SYSTRAYSUPPORT: UInt = 0x20000u

const val TF_IPPMF_FORPROCESS: UInt = 0x10000000u

const val TF_IPPMF_FORSESSION: UInt = 0x20000000u

const val TF_IPPMF_FORSYSTEMALL: UInt = 0x40000000u

const val TF_IPPMF_ENABLEPROFILE: UInt = 0x1u

const val TF_IPPMF_DISABLEPROFILE: UInt = 0x2u

const val TF_IPPMF_DONTCARECURRENTINPUTLANGUAGE: UInt = 0x4u

const val TF_RP_HIDDENINSETTINGUI: UInt = 0x2u

const val TF_RP_LOCALPROCESS: UInt = 0x4u

const val TF_RP_LOCALTHREAD: UInt = 0x8u

const val TF_RP_SUBITEMINSETTINGUI: UInt = 0x10u

const val TF_URP_ALLPROFILES: UInt = 0x2u

const val TF_URP_LOCALPROCESS: UInt = 0x4u

const val TF_URP_LOCALTHREAD: UInt = 0x8u

const val TF_IPSINK_FLAG_ACTIVE: UInt = 0x1u

const val TF_INVALID_EDIT_COOKIE: UInt = 0x0u

const val TF_POPF_ALL: UInt = 0x1u

const val TF_SD_READONLY: UInt = 0x1u

const val TF_SD_LOADING: UInt = 0x2u

const val TF_SS_DISJOINTSEL: UInt = 0x1u

const val TF_SS_REGIONS: UInt = 0x2u

const val TF_SS_TRANSITORY: UInt = 0x4u

const val TF_SS_TKBAUTOCORRECTENABLE: UInt = 0x10u

const val TF_SS_TKBPREDICTIONENABLE: UInt = 0x20u

const val TF_CHAR_EMBEDDED: UInt = 0xfffcu

const val TF_HF_OBJECT: UInt = 0x1u

const val TF_TF_MOVESTART: UInt = 0x1u

const val TF_TF_IGNOREEND: UInt = 0x2u

const val TF_ST_CORRECTION: UInt = 0x1u

const val TF_IE_CORRECTION: UInt = 0x1u

const val TF_TU_CORRECTION: UInt = 0x1u

const val TF_INVALID_COOKIE: UInt = 0xffffffffu

val TF_PROFILE_NEWPHONETIC: CValue<GUID> get() = guidOf(0xb2f9c502u, 0x1742u, 0x11d4u, 0x97900080c882687euL)

val TF_PROFILE_PHONETIC: CValue<GUID> get() = guidOf(0x761309deu, 0x317au, 0x11d4u, 0x9b5d0080c882687euL)

val TF_PROFILE_NEWCHANGJIE: CValue<GUID> get() = guidOf(0xf3ba907au, 0x6c7eu, 0x11d4u, 0x97fa0080c882687euL)

val TF_PROFILE_CHANGJIE: CValue<GUID> get() = guidOf(0x4bdf9f03u, 0xc7d3u, 0x11d4u, 0xb2ab0080c882687euL)

val TF_PROFILE_NEWQUICK: CValue<GUID> get() = guidOf(0xb883ba0u, 0xc1c7u, 0x11d4u, 0x87f90080c882687euL)

val TF_PROFILE_QUICK: CValue<GUID> get() = guidOf(0x6024b45fu, 0x5c54u, 0x11d4u, 0xb9210080c882687euL)

val TF_PROFILE_CANTONESE: CValue<GUID> get() = guidOf(0xaec109cu, 0x7e96u, 0x11d4u, 0xb2ef0080c882687euL)

val TF_PROFILE_PINYIN: CValue<GUID> get() = guidOf(0xf3ba9077u, 0x6c7eu, 0x11d4u, 0x97fa0080c882687euL)

val TF_PROFILE_SIMPLEFAST: CValue<GUID> get() = guidOf(0xfa550b04u, 0x5ad7u, 0x411fu, 0xa5acca038ec515d7uL)

val TF_PROFILE_WUBI: CValue<GUID> get() = guidOf(0x82590c13u, 0xf4ddu, 0x44f4u, 0xba1d8667246fdf8euL)

val TF_PROFILE_DAYI: CValue<GUID> get() = guidOf(0x37b2c25u, 0x480cu, 0x4d7fu, 0xb027d6ca6b69788auL)

val TF_PROFILE_ARRAY: CValue<GUID> get() = guidOf(0xd38eff65u, 0xaa46u, 0x4fd5u, 0x91a767845fb02f5buL)

val TF_PROFILE_YI: CValue<GUID> get() = guidOf(0x409c8376u, 0x7bu, 0x4357u, 0xae8e26316ee3fb0duL)

val TF_PROFILE_TIGRINYA: CValue<GUID> get() = guidOf(0x3cab88b7u, 0xcc3eu, 0x46a6u, 0x9765b772ad7761ffuL)

const val TF_E_NOCONVERSION: Int = -2147219968

const val TF_DICTATION_ON: UInt = 0x1u

const val TF_DICTATION_ENABLED: UInt = 0x2u

const val TF_COMMANDING_ENABLED: UInt = 0x4u

const val TF_COMMANDING_ON: UInt = 0x8u

const val TF_SPEECHUI_SHOWN: UInt = 0x10u

const val TF_SHOW_BALLOON: UInt = 0x1u

const val TF_DISABLE_BALLOON: UInt = 0x2u

const val TF_MENUREADY: UInt = 0x1u

const val TF_PROPUI_STATUS_SAVETOFILE: UInt = 0x1u

val GUID_INTEGRATIONSTYLE_SEARCHBOX: CValue<GUID> get() = guidOf(0xe6d1bd11u, 0x82f7u, 0x4903u, 0xae211a6397cde2ebuL)

const val TKBL_UNDEFINED: UInt = 0x0u

const val TKBL_CLASSIC_TRADITIONAL_CHINESE_PHONETIC: UInt = 0x404u

const val TKBL_CLASSIC_TRADITIONAL_CHINESE_CHANGJIE: UInt = 0xf042u

const val TKBL_CLASSIC_TRADITIONAL_CHINESE_DAYI: UInt = 0xf043u

const val TKBL_OPT_JAPANESE_ABC: UInt = 0x411u

const val TKBL_OPT_KOREAN_HANGUL_2_BULSIK: UInt = 0x412u

const val TKBL_OPT_SIMPLIFIED_CHINESE_PINYIN: UInt = 0x804u

const val TKBL_OPT_TRADITIONAL_CHINESE_PHONETIC: UInt = 0x404u

const val TF_FLOATINGLANGBAR_WNDTITLEW: String = "TF_FloatingLangBar_WndTitle"

const val TF_FLOATINGLANGBAR_WNDTITLEA: String = "TF_FloatingLangBar_WndTitle"

const val TF_FLOATINGLANGBAR_WNDTITLE: String = "TF_FloatingLangBar_WndTitle"

const val TF_LBI_ICON: UInt = 0x1u

const val TF_LBI_TEXT: UInt = 0x2u

const val TF_LBI_TOOLTIP: UInt = 0x4u

const val TF_LBI_BITMAP: UInt = 0x8u

const val TF_LBI_BALLOON: UInt = 0x10u

const val TF_LBI_CUSTOMUI: UInt = 0x20u

const val TF_LBI_STATUS: UInt = 0x10000u

const val TF_LBI_STYLE_HIDDENSTATUSCONTROL: UInt = 0x1u

const val TF_LBI_STYLE_SHOWNINTRAY: UInt = 0x2u

const val TF_LBI_STYLE_HIDEONNOOTHERITEMS: UInt = 0x4u

const val TF_LBI_STYLE_SHOWNINTRAYONLY: UInt = 0x8u

const val TF_LBI_STYLE_HIDDENBYDEFAULT: UInt = 0x10u

const val TF_LBI_STYLE_TEXTCOLORICON: UInt = 0x20u

const val TF_LBI_STYLE_BTN_BUTTON: UInt = 0x10000u

const val TF_LBI_STYLE_BTN_MENU: UInt = 0x20000u

const val TF_LBI_STYLE_BTN_TOGGLE: UInt = 0x40000u

const val TF_LBI_STATUS_HIDDEN: UInt = 0x1u

const val TF_LBI_STATUS_DISABLED: UInt = 0x2u

const val TF_LBI_STATUS_BTN_TOGGLED: UInt = 0x10000u

const val TF_LBI_BMPF_VERTICAL: UInt = 0x1u

const val TF_SFT_SHOWNORMAL: UInt = 0x1u

const val TF_SFT_DOCK: UInt = 0x2u

const val TF_SFT_MINIMIZED: UInt = 0x4u

const val TF_SFT_HIDDEN: UInt = 0x8u

const val TF_SFT_NOTRANSPARENCY: UInt = 0x10u

const val TF_SFT_LOWTRANSPARENCY: UInt = 0x20u

const val TF_SFT_HIGHTRANSPARENCY: UInt = 0x40u

const val TF_SFT_LABELS: UInt = 0x80u

const val TF_SFT_NOLABELS: UInt = 0x100u

const val TF_SFT_EXTRAICONSONMINIMIZED: UInt = 0x200u

const val TF_SFT_NOEXTRAICONSONMINIMIZED: UInt = 0x400u

const val TF_SFT_DESKBAND: UInt = 0x800u

const val TF_LBI_DESC_MAXLEN: UInt = 0x20u

const val TF_LBMENUF_CHECKED: UInt = 0x1u

const val TF_LBMENUF_SUBMENU: UInt = 0x2u

const val TF_LBMENUF_SEPARATOR: UInt = 0x4u

const val TF_LBMENUF_RADIOCHECKED: UInt = 0x8u

const val TF_LBMENUF_GRAYED: UInt = 0x10u

val GUID_PROP_INPUTSCOPE: CValue<GUID> get() = guidOf(0x1713dd5au, 0x68e7u, 0x4a5bu, 0x9af6592a595c778duL)

const val DCM_FLAGS_TASKENG: UInt = 0x1u

const val DCM_FLAGS_CTFMON: UInt = 0x2u

const val DCM_FLAGS_LOCALTHREADTSF: UInt = 0x4u

const val ILMCM_CHECKLAYOUTANDTIPENABLED: UInt = 0x1u

const val ILMCM_LANGUAGEBAROFF: UInt = 0x2u

val LIBID_MSAATEXTLib: CValue<GUID> get() = guidOf(0x150e2d7au, 0xdac1u, 0x4582u, 0x947d2a8fd78b82cduL)

const val TS_STRF_START: UInt = 0x0u

const val TS_STRF_MID: UInt = 0x1u

const val TS_STRF_END: UInt = 0x2u

val TSATTRID_OTHERS: CValue<GUID> get() = guidOf(0xb3c32af9u, 0x57d0u, 0x46a9u, 0xbca8dac238a13057uL)

val TSATTRID_Font: CValue<GUID> get() = guidOf(0x573ea825u, 0x749bu, 0x4f8au, 0x9cfd21c3605ca828uL)

val TSATTRID_Font_FaceName: CValue<GUID> get() = guidOf(0xb536aeb6u, 0x53bu, 0x4eb8u, 0xb65a50da1e81e72euL)

val TSATTRID_Font_SizePts: CValue<GUID> get() = guidOf(0xc8493302u, 0xa5e9u, 0x456du, 0xaf048005e4130f03uL)

val TSATTRID_Font_Style: CValue<GUID> get() = guidOf(0x68b2a77fu, 0x6b0eu, 0x4f28u, 0x8177571c2f3a42b1uL)

val TSATTRID_Font_Style_Bold: CValue<GUID> get() = guidOf(0x48813a43u, 0x8a20u, 0x4940u, 0x8e5897823f7b268auL)

val TSATTRID_Font_Style_Italic: CValue<GUID> get() = guidOf(0x8740682au, 0xa765u, 0x48e1u, 0xacfcd22222b2f810uL)

val TSATTRID_Font_Style_SmallCaps: CValue<GUID> get() = guidOf(0xfacb6bc6u, 0x9100u, 0x4cc6u, 0xb96911eea45a86b4uL)

val TSATTRID_Font_Style_Capitalize: CValue<GUID> get() = guidOf(0x7d85a3bau, 0xb4fdu, 0x43b3u, 0xbefc6b985c843141uL)

val TSATTRID_Font_Style_Uppercase: CValue<GUID> get() = guidOf(0x33a300e8u, 0xe340u, 0x4937u, 0xb6978f234045cd9auL)

val TSATTRID_Font_Style_Lowercase: CValue<GUID> get() = guidOf(0x76d8ccb5u, 0xca7bu, 0x4498u, 0x8ee9d5c4f6f74c60uL)

val TSATTRID_Font_Style_Animation: CValue<GUID> get() = guidOf(0xdcf73d22u, 0xe029u, 0x47b7u, 0xbb36f263a3d004ccuL)

val TSATTRID_Font_Style_Animation_LasVegasLights: CValue<GUID> get() = guidOf(0xf40423d5u, 0xf87u, 0x4f8fu, 0xbadae6d60c25e152uL)

val TSATTRID_Font_Style_Animation_BlinkingBackground: CValue<GUID> get() = guidOf(0x86e5b104u, 0x104u, 0x4b10u, 0xb58500f2527522b5uL)

val TSATTRID_Font_Style_Animation_SparkleText: CValue<GUID> get() = guidOf(0x533aad20u, 0x962cu, 0x4e9fu, 0x8c09b42ea4749711uL)

val TSATTRID_Font_Style_Animation_MarchingBlackAnts: CValue<GUID> get() = guidOf(0x7644e067u, 0xf186u, 0x4902u, 0xbfc6ec815aa20e9duL)

val TSATTRID_Font_Style_Animation_MarchingRedAnts: CValue<GUID> get() = guidOf(0x78368dadu, 0x50fbu, 0x4c6fu, 0x840bd486bb6cf781uL)

val TSATTRID_Font_Style_Animation_Shimmer: CValue<GUID> get() = guidOf(0x2ce31b58u, 0x5293u, 0x4c36u, 0x8809bf8bb51a27b3uL)

val TSATTRID_Font_Style_Animation_WipeDown: CValue<GUID> get() = guidOf(0x5872e874u, 0x367bu, 0x4803u, 0xb160c90ff62569d0uL)

val TSATTRID_Font_Style_Animation_WipeRight: CValue<GUID> get() = guidOf(0xb855cbe3u, 0x3d2cu, 0x4600u, 0xb1e9e1c9ce02f842uL)

val TSATTRID_Font_Style_Emboss: CValue<GUID> get() = guidOf(0xbd8ed742u, 0x349eu, 0x4e37u, 0x82fb437979cb53a7uL)

val TSATTRID_Font_Style_Engrave: CValue<GUID> get() = guidOf(0x9c3371deu, 0x8332u, 0x4897u, 0xbe5d89233223179auL)

val TSATTRID_Font_Style_Hidden: CValue<GUID> get() = guidOf(0xb1e28770u, 0x881cu, 0x475fu, 0x863f887a647b1090uL)

val TSATTRID_Font_Style_Kerning: CValue<GUID> get() = guidOf(0xcc26e1b4u, 0x2f9au, 0x47c8u, 0x8bffbf1eb7cce0dduL)

val TSATTRID_Font_Style_Outlined: CValue<GUID> get() = guidOf(0x10e6db31u, 0xdb0du, 0x4ac6u, 0xa7f59c9cff6f2ab4uL)

val TSATTRID_Font_Style_Position: CValue<GUID> get() = guidOf(0x15cd26abu, 0xf2fbu, 0x4062u, 0xb5a69a49e1a5cc0buL)

val TSATTRID_Font_Style_Protected: CValue<GUID> get() = guidOf(0x1c557cb2u, 0x14cfu, 0x4554u, 0xa574ecb2f7e7efd4uL)

val TSATTRID_Font_Style_Shadow: CValue<GUID> get() = guidOf(0x5f686d2fu, 0xc6cdu, 0x4c56u, 0x8a1a994a4b9766beuL)

val TSATTRID_Font_Style_Spacing: CValue<GUID> get() = guidOf(0x98c1200du, 0x8f06u, 0x409au, 0x8e496a554bf7c153uL)

val TSATTRID_Font_Style_Weight: CValue<GUID> get() = guidOf(0x12f3189cu, 0x8bb0u, 0x461bu, 0xb1faeaf907047fe0uL)

val TSATTRID_Font_Style_Height: CValue<GUID> get() = guidOf(0x7e937477u, 0x12e6u, 0x458bu, 0x926a1fa44ee8f391uL)

val TSATTRID_Font_Style_Underline: CValue<GUID> get() = guidOf(0xc3c9c9f3u, 0x7902u, 0x444bu, 0x9a7b48e70f4b50f7uL)

val TSATTRID_Font_Style_Underline_Single: CValue<GUID> get() = guidOf(0x1b6720e5u, 0xf73u, 0x4951u, 0xa6b36f19e43c9461uL)

val TSATTRID_Font_Style_Underline_Double: CValue<GUID> get() = guidOf(0x74d24aa6u, 0x1db3u, 0x4c69u, 0xa17631120e7586d5uL)

val TSATTRID_Font_Style_Strikethrough: CValue<GUID> get() = guidOf(0xc562193u, 0x2d08u, 0x4668u, 0x9601ced41309d7afuL)

val TSATTRID_Font_Style_Strikethrough_Single: CValue<GUID> get() = guidOf(0x75d736b6u, 0x3c8fu, 0x4b97u, 0xab781877cb990d31uL)

val TSATTRID_Font_Style_Strikethrough_Double: CValue<GUID> get() = guidOf(0x62489b31u, 0xa3e7u, 0x4f94u, 0xac43ebaf8fcc7a9fuL)

val TSATTRID_Font_Style_Overline: CValue<GUID> get() = guidOf(0xe3989f4au, 0x992bu, 0x4301u, 0x8ce1a5b7c6d1f3c8uL)

val TSATTRID_Font_Style_Overline_Single: CValue<GUID> get() = guidOf(0x8440d94cu, 0x51ceu, 0x47b2u, 0x8d4c15751e5f721buL)

val TSATTRID_Font_Style_Overline_Double: CValue<GUID> get() = guidOf(0xdc46063au, 0xe115u, 0x46e3u, 0xbcd8ca6772aa95b4uL)

val TSATTRID_Font_Style_Blink: CValue<GUID> get() = guidOf(0xbfb2c036u, 0x7acfu, 0x4532u, 0xb720b416dd7765a8uL)

val TSATTRID_Font_Style_Subscript: CValue<GUID> get() = guidOf(0x5774fb84u, 0x389bu, 0x43bcu, 0xa74b1568347cf0f4uL)

val TSATTRID_Font_Style_Superscript: CValue<GUID> get() = guidOf(0x2ea4993cu, 0x563cu, 0x49aau, 0x93720bef09a9255buL)

val TSATTRID_Font_Style_Color: CValue<GUID> get() = guidOf(0x857a7a37u, 0xb8afu, 0x4e9au, 0x81b4acf700c8411buL)

val TSATTRID_Font_Style_BackgroundColor: CValue<GUID> get() = guidOf(0xb50eaa4eu, 0x3091u, 0x4468u, 0x81dbd79ea190c7c7uL)

val TSATTRID_Text: CValue<GUID> get() = guidOf(0x7edb8e68u, 0x81f9u, 0x449du, 0xa15a87a8388faac0uL)

val TSATTRID_Text_VerticalWriting: CValue<GUID> get() = guidOf(0x6bba8195u, 0x46fu, 0x4ea9u, 0xb31197fd66c4274buL)

val TSATTRID_Text_RightToLeft: CValue<GUID> get() = guidOf(0xca666e71u, 0x1b08u, 0x453du, 0xbfdd28e08c8aaf7auL)

val TSATTRID_Text_Orientation: CValue<GUID> get() = guidOf(0x6bab707fu, 0x8785u, 0x4c39u, 0x8b5296f878303ffbuL)

val TSATTRID_Text_Language: CValue<GUID> get() = guidOf(0xd8c04ef1u, 0x5753u, 0x4c25u, 0x888785443fe5f819uL)

val TSATTRID_Text_ReadOnly: CValue<GUID> get() = guidOf(0x85836617u, 0xde32u, 0x4afdu, 0xa50fa2db110e6e4duL)

val TSATTRID_Text_EmbeddedObject: CValue<GUID> get() = guidOf(0x7edb8e68u, 0x81f9u, 0x449du, 0xa15a87a8388faac0uL)

val TSATTRID_Text_Alignment: CValue<GUID> get() = guidOf(0x139941e6u, 0x1767u, 0x456du, 0x938e35ba568b5cd4uL)

val TSATTRID_Text_Alignment_Left: CValue<GUID> get() = guidOf(0x16ae95d3u, 0x6361u, 0x43a2u, 0x8495d00f397f1693uL)

val TSATTRID_Text_Alignment_Right: CValue<GUID> get() = guidOf(0xb36f0f98u, 0x1b9eu, 0x4360u, 0x861603fb08a78456uL)

val TSATTRID_Text_Alignment_Center: CValue<GUID> get() = guidOf(0xa4a95c16u, 0x53bfu, 0x4d55u, 0x8b874bdd8d4275fcuL)

val TSATTRID_Text_Alignment_Justify: CValue<GUID> get() = guidOf(0xed350740u, 0xa0f7u, 0x42d3u, 0x8ea8f81b6488faf0uL)

val TSATTRID_Text_Link: CValue<GUID> get() = guidOf(0x47cd9051u, 0x3722u, 0x4cd8u, 0xb7c84e17ca1759f5uL)

val TSATTRID_Text_Hyphenation: CValue<GUID> get() = guidOf(0xdadf4525u, 0x618eu, 0x49ebu, 0xb1a83b68bd7648e3uL)

val TSATTRID_Text_Para: CValue<GUID> get() = guidOf(0x5edc5822u, 0x99dcu, 0x4dd6u, 0xaec3b62baa5b2e7cuL)

val TSATTRID_Text_Para_FirstLineIndent: CValue<GUID> get() = guidOf(0x7c97a13u, 0x7472u, 0x4dd8u, 0x90a991e3d7e4f29cuL)

val TSATTRID_Text_Para_LeftIndent: CValue<GUID> get() = guidOf(0xfb2848e9u, 0x7471u, 0x41c9u, 0xb6b38a1450e01897uL)

val TSATTRID_Text_Para_RightIndent: CValue<GUID> get() = guidOf(0x2c7f26f9u, 0xa5e2u, 0x48dau, 0xb98a520cb16513bfuL)

val TSATTRID_Text_Para_SpaceAfter: CValue<GUID> get() = guidOf(0x7b0a3f55u, 0x22dcu, 0x425fu, 0xa41193da1d8f9baauL)

val TSATTRID_Text_Para_SpaceBefore: CValue<GUID> get() = guidOf(0x8df98589u, 0x194au, 0x4601u, 0xb2519865a3e906dduL)

val TSATTRID_Text_Para_LineSpacing: CValue<GUID> get() = guidOf(0x699b380du, 0x7f8cu, 0x46d6u, 0xa73bdfe3d1538df3uL)

val TSATTRID_Text_Para_LineSpacing_Single: CValue<GUID> get() = guidOf(0xed350740u, 0xa0f7u, 0x42d3u, 0x8ea8f81b6488faf0uL)

val TSATTRID_Text_Para_LineSpacing_OnePtFive: CValue<GUID> get() = guidOf(0x428a021u, 0x397u, 0x4b57u, 0x9a170795994cd3c5uL)

val TSATTRID_Text_Para_LineSpacing_Double: CValue<GUID> get() = guidOf(0x82fb1805u, 0xa6c4u, 0x4231u, 0xac126260af2aba28uL)

val TSATTRID_Text_Para_LineSpacing_AtLeast: CValue<GUID> get() = guidOf(0xadfedf31u, 0x2d44u, 0x4434u, 0xa5ff7f4c4990a905uL)

val TSATTRID_Text_Para_LineSpacing_Exactly: CValue<GUID> get() = guidOf(0x3d45ad40u, 0x23deu, 0x48d7u, 0xa6b3765420c620ccuL)

val TSATTRID_Text_Para_LineSpacing_Multiple: CValue<GUID> get() = guidOf(0x910f1e3cu, 0xd6d0u, 0x4f65u, 0x8a3c42b4b31868c5uL)

val TSATTRID_List: CValue<GUID> get() = guidOf(0x436d673bu, 0x26f1u, 0x4aeeu, 0x9e658f83a4ed4884uL)

val TSATTRID_List_LevelIndel: CValue<GUID> get() = guidOf(0x7f7cc899u, 0x311fu, 0x487bu, 0xad5de2a459e12d42uL)

val TSATTRID_List_Type: CValue<GUID> get() = guidOf(0xae3e665eu, 0x4bceu, 0x49e3u, 0xa0fe2db47d3a17aeuL)

val TSATTRID_List_Type_Bullet: CValue<GUID> get() = guidOf(0xbccd77c5u, 0x4c4du, 0x4ce2u, 0xb102559f3b2bfceauL)

val TSATTRID_List_Type_Arabic: CValue<GUID> get() = guidOf(0x1338c5d6u, 0x98a3u, 0x4fa3u, 0x9bd17a60eef8e9e0uL)

val TSATTRID_List_Type_LowerLetter: CValue<GUID> get() = guidOf(0x96372285u, 0xf3cfu, 0x491eu, 0xa9253832347fd237uL)

val TSATTRID_List_Type_UpperLetter: CValue<GUID> get() = guidOf(0x7987b7cdu, 0xce52u, 0x428bu, 0x9b95a357f6f10c45uL)

val TSATTRID_List_Type_LowerRoman: CValue<GUID> get() = guidOf(0x90466262u, 0x3980u, 0x4b8eu, 0x9368918bd1218a41uL)

val TSATTRID_List_Type_UpperRoman: CValue<GUID> get() = guidOf(0xf6ab552u, 0x4a80u, 0x467fu, 0xb2f1127e2aa3ba9euL)

val TSATTRID_App: CValue<GUID> get() = guidOf(0xa80f77dfu, 0x4237u, 0x40e5u, 0x849cb5fa51c13ac7uL)

val TSATTRID_App_IncorrectSpelling: CValue<GUID> get() = guidOf(0xf42de43cu, 0xef12u, 0x430du, 0x944c9a08970a25d2uL)

val TSATTRID_App_IncorrectGrammar: CValue<GUID> get() = guidOf(0xbd54e398u, 0xad03u, 0x4b74u, 0xb6b35edb19996388uL)

fun DoMsCtfMonitor(dwFlags: UInt, hEventForServiceStop: CPointer<*>?): Int = proc(procs, 0, "MsCtfMonitor.dll", "DoMsCtfMonitor").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), address(hEventForServiceStop))

fun DoMsCtfMonitor(dwFlags: UInt, hEventForServiceStop: CValuesRef<*>?): Int = memScoped { DoMsCtfMonitor(dwFlags, hEventForServiceStop?.getPointer(this)) }

fun InitLocalMsCtfMonitor(dwFlags: UInt): Int = proc(procs, 1, "MsCtfMonitor.dll", "InitLocalMsCtfMonitor").toCPointer<CFunction<(Int) -> Int>>()!!(dwFlags.toInt())

fun UninitLocalMsCtfMonitor(): Int = proc(procs, 2, "MsCtfMonitor.dll", "UninitLocalMsCtfMonitor").toCPointer<CFunction<() -> Int>>()!!()

val DocWrap: CValue<GUID> get() = guidOf(0xbf426f7eu, 0x7a5eu, 0x44d6u, 0x830ca390ea9462a3uL)

typealias GET_TEXT_AND_PROPERTY_UPDATES_FLAGS = UInt

const val TF_GTP_NONE: UInt = 0x0u

const val TF_GTP_INCL_TEXT: UInt = 0x1u

private fun abiIAccClientDocMgr_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccClientDocMgr_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAccClientDocMgr_5(self: COpaquePointer?, a0: CValue<platform.windows.POINT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>()), address(a1), address(a2)) }

private fun abiIAccClientDocMgr_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAccClientDocMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocuments(enumUnknown: CPointer<*>?): Int = checkHresult(abiIAccClientDocMgr_3(ptr, enumUnknown))
    fun GetDocuments(enumUnknown: CValuesRef<*>?): Int = memScoped { GetDocuments(enumUnknown?.getPointer(this)) }
    fun LookupByHWND(hWnd: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIAccClientDocMgr_4(ptr, hWnd, riid, ppunk))
    fun LookupByHWND(hWnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { LookupByHWND(hWnd?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun LookupByPoint(pt: CValue<platform.windows.POINT>, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIAccClientDocMgr_5(ptr, pt, riid, ppunk))
    fun LookupByPoint(pt: CValue<platform.windows.POINT>, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { LookupByPoint(pt, riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun GetFocused(riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIAccClientDocMgr_6(ptr, riid, ppunk))
    fun GetFocused(riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetFocused(riid?.getPointer(this), ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c896039u, 0x7b6du, 0x49e6u, 0xa8c145116a98292buL)
    }
}

interface IAccClientDocMgrImpl {
    fun GetDocuments(enumUnknown: COpaquePointer?): Int
    fun LookupByHWND(hWnd: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun GetFocused(riid: COpaquePointer?, ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c896039u, 0x7b6du, 0x49e6u, 0xa8c145116a98292buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c896039u, 0x7b6du, 0x49e6u, 0xa8c145116a98292buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccClientDocMgrImpl).GetDocuments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccClientDocMgrImpl).LookupByHWND(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccClientDocMgrImpl).GetFocused(a0, a1) } },
            ))
        }
    }
}

private fun abiIAccDictionary_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIAccDictionary_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccDictionary_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccDictionary_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccDictionary_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3), address(a4)) }

open class IAccDictionary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLocalizedString(Term: CPointer<*>?, lcid: UInt, pResult: CPointer<*>?, plcid: CPointer<*>?): Int = checkHresult(abiIAccDictionary_3(ptr, Term, lcid, pResult, plcid))
    fun GetLocalizedString(Term: CValuesRef<*>?, lcid: UInt, pResult: CValuesRef<*>?, plcid: CValuesRef<*>?): Int = memScoped { GetLocalizedString(Term?.getPointer(this), lcid, pResult?.getPointer(this), plcid?.getPointer(this)) }
    fun GetParentTerm(Term: CPointer<*>?, pParentTerm: CPointer<*>?): Int = checkHresult(abiIAccDictionary_4(ptr, Term, pParentTerm))
    fun GetParentTerm(Term: CValuesRef<*>?, pParentTerm: CValuesRef<*>?): Int = memScoped { GetParentTerm(Term?.getPointer(this), pParentTerm?.getPointer(this)) }
    fun GetMnemonicString(Term: CPointer<*>?, pResult: CPointer<*>?): Int = checkHresult(abiIAccDictionary_5(ptr, Term, pResult))
    fun GetMnemonicString(Term: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { GetMnemonicString(Term?.getPointer(this), pResult?.getPointer(this)) }
    fun LookupMnemonicTerm(bstrMnemonic: CPointer<*>?, pTerm: CPointer<*>?): Int = checkHresult(abiIAccDictionary_6(ptr, bstrMnemonic, pTerm))
    fun LookupMnemonicTerm(bstrMnemonic: CValuesRef<*>?, pTerm: CValuesRef<*>?): Int = memScoped { LookupMnemonicTerm(bstrMnemonic?.getPointer(this), pTerm?.getPointer(this)) }
    fun ConvertValueToString(Term: CPointer<*>?, lcid: UInt, varValue: CValue<windows.win32.system.variant.VARIANT>, pbstrResult: CPointer<*>?, plcid: CPointer<*>?): Int = checkHresult(abiIAccDictionary_7(ptr, Term, lcid, varValue, pbstrResult, plcid))
    fun ConvertValueToString(Term: CValuesRef<*>?, lcid: UInt, varValue: CValue<windows.win32.system.variant.VARIANT>, pbstrResult: CValuesRef<*>?, plcid: CValuesRef<*>?): Int = memScoped { ConvertValueToString(Term?.getPointer(this), lcid, varValue, pbstrResult?.getPointer(this), plcid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc4cb5fu, 0xd737u, 0x474du, 0xade95ccfc9bc1cc9uL)
    }
}

interface IAccDictionaryImpl {
    fun GetLocalizedString(Term: COpaquePointer?, lcid: UInt, pResult: COpaquePointer?, plcid: COpaquePointer?): Int
    fun GetParentTerm(Term: COpaquePointer?, pParentTerm: COpaquePointer?): Int
    fun GetMnemonicString(Term: COpaquePointer?, pResult: COpaquePointer?): Int
    fun LookupMnemonicTerm(bstrMnemonic: COpaquePointer?, pTerm: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc4cb5fu, 0xd737u, 0x474du, 0xade95ccfc9bc1cc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dc4cb5fu, 0xd737u, 0x474du, 0xade95ccfc9bc1cc9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAccDictionaryImpl).GetLocalizedString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccDictionaryImpl).GetParentTerm(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccDictionaryImpl).GetMnemonicString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccDictionaryImpl).LookupMnemonicTerm(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIAccServerDocMgr_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccServerDocMgr_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccServerDocMgr_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAccServerDocMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NewDocument(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIAccServerDocMgr_3(ptr, riid, punk))
    fun NewDocument(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { NewDocument(riid?.getPointer(this), punk?.getPointer(this)) }
    fun RevokeDocument(punk: CPointer<*>?): Int = checkHresult(abiIAccServerDocMgr_4(ptr, punk))
    fun RevokeDocument(punk: CValuesRef<*>?): Int = memScoped { RevokeDocument(punk?.getPointer(this)) }
    fun OnDocumentFocus(punk: CPointer<*>?): Int = checkHresult(abiIAccServerDocMgr_5(ptr, punk))
    fun OnDocumentFocus(punk: CValuesRef<*>?): Int = memScoped { OnDocumentFocus(punk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad7c73cfu, 0x6dd5u, 0x4855u, 0xabc2b04bad5b9153uL)
    }
}

interface IAccServerDocMgrImpl {
    fun NewDocument(riid: COpaquePointer?, punk: COpaquePointer?): Int
    fun RevokeDocument(punk: COpaquePointer?): Int
    fun OnDocumentFocus(punk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad7c73cfu, 0x6dd5u, 0x4855u, 0xabc2b04bad5b9153uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad7c73cfu, 0x6dd5u, 0x4855u, 0xabc2b04bad5b9153uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccServerDocMgrImpl).NewDocument(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccServerDocMgrImpl).RevokeDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccServerDocMgrImpl).OnDocumentFocus(a0) } },
            ))
        }
    }
}

private fun abiIAccStore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccStore_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccStore_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAccStore_7(self: COpaquePointer?, a0: CValue<platform.windows.POINT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>()), address(a1), address(a2)) }

private fun abiIAccStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAccStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Register(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIAccStore_3(ptr, riid, punk))
    fun Register(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { Register(riid?.getPointer(this), punk?.getPointer(this)) }
    fun Unregister(punk: CPointer<*>?): Int = checkHresult(abiIAccStore_4(ptr, punk))
    fun Unregister(punk: CValuesRef<*>?): Int = memScoped { Unregister(punk?.getPointer(this)) }
    fun GetDocuments(enumUnknown: CPointer<*>?): Int = checkHresult(abiIAccStore_5(ptr, enumUnknown))
    fun GetDocuments(enumUnknown: CValuesRef<*>?): Int = memScoped { GetDocuments(enumUnknown?.getPointer(this)) }
    fun LookupByHWND(hWnd: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIAccStore_6(ptr, hWnd, riid, ppunk))
    fun LookupByHWND(hWnd: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { LookupByHWND(hWnd?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun LookupByPoint(pt: CValue<platform.windows.POINT>, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIAccStore_7(ptr, pt, riid, ppunk))
    fun LookupByPoint(pt: CValue<platform.windows.POINT>, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { LookupByPoint(pt, riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun OnDocumentFocus(punk: CPointer<*>?): Int = checkHresult(abiIAccStore_8(ptr, punk))
    fun OnDocumentFocus(punk: CValuesRef<*>?): Int = memScoped { OnDocumentFocus(punk?.getPointer(this)) }
    fun GetFocused(riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIAccStore_9(ptr, riid, ppunk))
    fun GetFocused(riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetFocused(riid?.getPointer(this), ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2cd4a63u, 0x2b72u, 0x4d48u, 0xb73995e4765195bauL)
    }
}

interface IAccStoreImpl {
    fun Register(riid: COpaquePointer?, punk: COpaquePointer?): Int
    fun Unregister(punk: COpaquePointer?): Int
    fun GetDocuments(enumUnknown: COpaquePointer?): Int
    fun LookupByHWND(hWnd: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun OnDocumentFocus(punk: COpaquePointer?): Int
    fun GetFocused(riid: COpaquePointer?, ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2cd4a63u, 0x2b72u, 0x4d48u, 0xb73995e4765195bauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2cd4a63u, 0x2b72u, 0x4d48u, 0xb73995e4765195bauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccStoreImpl).Register(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccStoreImpl).Unregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccStoreImpl).GetDocuments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccStoreImpl).LookupByHWND(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccStoreImpl).OnDocumentFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccStoreImpl).GetFocused(a0, a1) } },
            ))
        }
    }
}

private fun abiIAnchor_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAnchor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnchor_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAnchor_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAnchor_7(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiIAnchor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnchor_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIAnchor_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAnchor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnchor_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAnchor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAnchor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGravity(gravity: Int): Int = checkHresult(abiIAnchor_3(ptr, gravity))
    fun GetGravity(pgravity: CPointer<*>?): Int = checkHresult(abiIAnchor_4(ptr, pgravity))
    fun GetGravity(pgravity: CValuesRef<*>?): Int = memScoped { GetGravity(pgravity?.getPointer(this)) }
    fun IsEqual(paWith: CPointer<*>?, pfEqual: CPointer<*>?): Int = checkHresult(abiIAnchor_5(ptr, paWith, pfEqual))
    fun IsEqual(paWith: CValuesRef<*>?, pfEqual: CValuesRef<*>?): Int = memScoped { IsEqual(paWith?.getPointer(this), pfEqual?.getPointer(this)) }
    fun Compare(paWith: CPointer<*>?, plResult: CPointer<*>?): Int = checkHresult(abiIAnchor_6(ptr, paWith, plResult))
    fun Compare(paWith: CValuesRef<*>?, plResult: CValuesRef<*>?): Int = memScoped { Compare(paWith?.getPointer(this), plResult?.getPointer(this)) }
    fun Shift(dwFlags: UInt, cchReq: Int, pcch: CPointer<*>?, paHaltAnchor: CPointer<*>?): Int = checkHresult(abiIAnchor_7(ptr, dwFlags, cchReq, pcch, paHaltAnchor))
    fun Shift(dwFlags: UInt, cchReq: Int, pcch: CValuesRef<*>?, paHaltAnchor: CValuesRef<*>?): Int = memScoped { Shift(dwFlags, cchReq, pcch?.getPointer(this), paHaltAnchor?.getPointer(this)) }
    fun ShiftTo(paSite: CPointer<*>?): Int = checkHresult(abiIAnchor_8(ptr, paSite))
    fun ShiftTo(paSite: CValuesRef<*>?): Int = memScoped { ShiftTo(paSite?.getPointer(this)) }
    fun ShiftRegion(dwFlags: UInt, dir: Int, pfNoRegion: CPointer<*>?): Int = checkHresult(abiIAnchor_9(ptr, dwFlags, dir, pfNoRegion))
    fun ShiftRegion(dwFlags: UInt, dir: Int, pfNoRegion: CValuesRef<*>?): Int = memScoped { ShiftRegion(dwFlags, dir, pfNoRegion?.getPointer(this)) }
    fun SetChangeHistoryMask(dwMask: UInt): Int = checkHresult(abiIAnchor_10(ptr, dwMask))
    fun GetChangeHistory(pdwHistory: CPointer<*>?): Int = checkHresult(abiIAnchor_11(ptr, pdwHistory))
    fun GetChangeHistory(pdwHistory: CValuesRef<*>?): Int = memScoped { GetChangeHistory(pdwHistory?.getPointer(this)) }
    fun ClearChangeHistory(): Int = checkHresult(abiIAnchor_12(ptr))
    fun Clone(ppaClone: CPointer<*>?): Int = checkHresult(abiIAnchor_13(ptr, ppaClone))
    fun Clone(ppaClone: CValuesRef<*>?): Int = memScoped { Clone(ppaClone?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeb7e34u, 0x5a60u, 0x4356u, 0x8ef7abdec2ff7cf8uL)
    }
}

interface IAnchorImpl {
    fun SetGravity(gravity: Int): Int
    fun GetGravity(pgravity: COpaquePointer?): Int
    fun IsEqual(paWith: COpaquePointer?, pfEqual: COpaquePointer?): Int
    fun Compare(paWith: COpaquePointer?, plResult: COpaquePointer?): Int
    fun Shift(dwFlags: UInt, cchReq: Int, pcch: COpaquePointer?, paHaltAnchor: COpaquePointer?): Int
    fun ShiftTo(paSite: COpaquePointer?): Int
    fun ShiftRegion(dwFlags: UInt, dir: Int, pfNoRegion: COpaquePointer?): Int
    fun SetChangeHistoryMask(dwMask: UInt): Int
    fun GetChangeHistory(pdwHistory: COpaquePointer?): Int
    fun ClearChangeHistory(): Int
    fun Clone(ppaClone: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeb7e34u, 0x5a60u, 0x4356u, 0x8ef7abdec2ff7cf8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfeb7e34u, 0x5a60u, 0x4356u, 0x8ef7abdec2ff7cf8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAnchorImpl).SetGravity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).GetGravity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).Compare(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).Shift(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).ShiftTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).ShiftRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IAnchorImpl).SetChangeHistoryMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).GetChangeHistory(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).ClearChangeHistory() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnchorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIClonableWrapper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IClonableWrapper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CloneNewWrapper(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIClonableWrapper_3(ptr, riid, ppv))
    fun CloneNewWrapper(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CloneNewWrapper(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb33e75ffu, 0xe84cu, 0x4dcau, 0xa25c33b8dc003374uL)
    }
}

interface IClonableWrapperImpl {
    fun CloneNewWrapper(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb33e75ffu, 0xe84cu, 0x4dcau, 0xa25c33b8dc003374uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb33e75ffu, 0xe84cu, 0x4dcau, 0xa25c33b8dc003374uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IClonableWrapperImpl).CloneNewWrapper(a0, a1) } },
            ))
        }
    }
}

private fun abiICoCreateLocally_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), byValue(a6.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ICoCreateLocally(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CoCreateLocally(rclsid: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, punk: CPointer<*>?, riidParam: CPointer<*>?, punkParam: CPointer<*>?, varParam: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiICoCreateLocally_3(ptr, rclsid, dwClsContext, riid, punk, riidParam, punkParam, varParam))
    fun CoCreateLocally(rclsid: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, punk: CValuesRef<*>?, riidParam: CValuesRef<*>?, punkParam: CValuesRef<*>?, varParam: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { CoCreateLocally(rclsid?.getPointer(this), dwClsContext, riid?.getPointer(this), punk?.getPointer(this), riidParam?.getPointer(this), punkParam?.getPointer(this), varParam) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3de00aau, 0xf272u, 0x41e3u, 0x99cb03c5e8114ea0uL)
    }
}

interface ICoCreateLocallyImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3de00aau, 0xf272u, 0x41e3u, 0x99cb03c5e8114ea0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3de00aau, 0xf272u, 0x41e3u, 0x99cb03c5e8114ea0uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiICoCreatedLocally_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ICoCreatedLocally(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LocalInit(punkLocalObject: CPointer<*>?, riidParam: CPointer<*>?, punkParam: CPointer<*>?, varParam: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiICoCreatedLocally_3(ptr, punkLocalObject, riidParam, punkParam, varParam))
    fun LocalInit(punkLocalObject: CValuesRef<*>?, riidParam: CValuesRef<*>?, punkParam: CValuesRef<*>?, varParam: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { LocalInit(punkLocalObject?.getPointer(this), riidParam?.getPointer(this), punkParam?.getPointer(this), varParam) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa53eb6cu, 0x1908u, 0x4742u, 0x8cff2cee2e93f94cuL)
    }
}

interface ICoCreatedLocallyImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa53eb6cu, 0x1908u, 0x4742u, 0x8cff2cee2e93f94cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa53eb6cu, 0x1908u, 0x4742u, 0x8cff2cee2e93f94cuL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIDocWrap_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDocWrap_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDocWrap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDoc(riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiIDocWrap_3(ptr, riid, punk))
    fun SetDoc(riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { SetDoc(riid?.getPointer(this), punk?.getPointer(this)) }
    fun GetWrappedDoc(riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiIDocWrap_4(ptr, riid, ppunk))
    fun GetWrappedDoc(riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetWrappedDoc(riid?.getPointer(this), ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcd285feu, 0xbe0u, 0x43bdu, 0x99c9aaaec513c555uL)
    }
}

interface IDocWrapImpl {
    fun SetDoc(riid: COpaquePointer?, punk: COpaquePointer?): Int
    fun GetWrappedDoc(riid: COpaquePointer?, ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcd285feu, 0xbe0u, 0x43bdu, 0x99c9aaaec513c555uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcd285feu, 0xbe0u, 0x43bdu, 0x99c9aaaec513c555uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDocWrapImpl).SetDoc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDocWrapImpl).GetWrappedDoc(a0, a1) } },
            ))
        }
    }
}

private fun abiIEnumITfCompositionView_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumITfCompositionView_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumITfCompositionView_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumITfCompositionView_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumITfCompositionView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumITfCompositionView_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgCompositionView: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumITfCompositionView_4(ptr, ulCount, rgCompositionView, pcFetched))
    fun Next(ulCount: UInt, rgCompositionView: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgCompositionView?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumITfCompositionView_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumITfCompositionView_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5efd22bau, 0x7838u, 0x46cbu, 0x88e2cadb14124f8fuL)
    }
}

interface IEnumITfCompositionViewImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgCompositionView: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5efd22bau, 0x7838u, 0x46cbu, 0x88e2cadb14124f8fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5efd22bau, 0x7838u, 0x46cbu, 0x88e2cadb14124f8fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumITfCompositionViewImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumITfCompositionViewImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumITfCompositionViewImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumITfCompositionViewImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumSpeechCommands_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumSpeechCommands_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSpeechCommands_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSpeechCommands_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumSpeechCommands(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSpeechCommands_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, pSpCmds: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumSpeechCommands_4(ptr, ulCount, pSpCmds, pcFetched))
    fun Next(ulCount: UInt, pSpCmds: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, pSpCmds?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumSpeechCommands_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumSpeechCommands_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c5dac4fu, 0x83cu, 0x4b85u, 0xa4c971746048adcauL)
    }
}

interface IEnumSpeechCommandsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, pSpCmds: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c5dac4fu, 0x83cu, 0x4b85u, 0xa4c971746048adcauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c5dac4fu, 0x83cu, 0x4b85u, 0xa4c971746048adcauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSpeechCommandsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSpeechCommandsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSpeechCommandsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSpeechCommandsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfCandidates_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfCandidates_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfCandidates_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfCandidates_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfCandidates(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfCandidates_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, ppCand: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfCandidates_4(ptr, ulCount, ppCand, pcFetched))
    fun Next(ulCount: UInt, ppCand: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, ppCand?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfCandidates_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfCandidates_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdefb1926u, 0x6c80u, 0x4ce8u, 0x87d4d6b72b812bdeuL)
    }
}

interface IEnumTfCandidatesImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, ppCand: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdefb1926u, 0x6c80u, 0x4ce8u, 0x87d4d6b72b812bdeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdefb1926u, 0x6c80u, 0x4ce8u, 0x87d4d6b72b812bdeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfCandidatesImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfCandidatesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfCandidatesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfCandidatesImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfContextViews_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfContextViews_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfContextViews_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfContextViews_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfContextViews(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfContextViews_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgViews: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfContextViews_4(ptr, ulCount, rgViews, pcFetched))
    fun Next(ulCount: UInt, rgViews: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgViews?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfContextViews_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfContextViews_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0c0f8ddu, 0xcf38u, 0x44e1u, 0xbb0f68cf0d551c78uL)
    }
}

interface IEnumTfContextViewsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgViews: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0c0f8ddu, 0xcf38u, 0x44e1u, 0xbb0f68cf0d551c78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0c0f8ddu, 0xcf38u, 0x44e1u, 0xbb0f68cf0d551c78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfContextViewsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfContextViewsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfContextViewsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfContextViewsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfContexts_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfContexts_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfContexts_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfContexts_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfContexts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfContexts_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgContext: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfContexts_4(ptr, ulCount, rgContext, pcFetched))
    fun Next(ulCount: UInt, rgContext: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgContext?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfContexts_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfContexts_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f1a7ea6u, 0x1654u, 0x4502u, 0xa86eb2902344d507uL)
    }
}

interface IEnumTfContextsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgContext: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f1a7ea6u, 0x1654u, 0x4502u, 0xa86eb2902344d507uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f1a7ea6u, 0x1654u, 0x4502u, 0xa86eb2902344d507uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfContextsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfContextsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfContextsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfContextsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfDisplayAttributeInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfDisplayAttributeInfo_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfDisplayAttributeInfo_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfDisplayAttributeInfo_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfDisplayAttributeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfDisplayAttributeInfo_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgInfo: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfDisplayAttributeInfo_4(ptr, ulCount, rgInfo, pcFetched))
    fun Next(ulCount: UInt, rgInfo: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgInfo?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfDisplayAttributeInfo_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfDisplayAttributeInfo_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cef04d7u, 0xcb75u, 0x4e80u, 0xa7ab5f5bc7d332deuL)
    }
}

interface IEnumTfDisplayAttributeInfoImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgInfo: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cef04d7u, 0xcb75u, 0x4e80u, 0xa7ab5f5bc7d332deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7cef04d7u, 0xcb75u, 0x4e80u, 0xa7ab5f5bc7d332deuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfDisplayAttributeInfoImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfDisplayAttributeInfoImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfDisplayAttributeInfoImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfDisplayAttributeInfoImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfDocumentMgrs_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfDocumentMgrs_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfDocumentMgrs_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfDocumentMgrs_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfDocumentMgrs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfDocumentMgrs_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgDocumentMgr: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfDocumentMgrs_4(ptr, ulCount, rgDocumentMgr, pcFetched))
    fun Next(ulCount: UInt, rgDocumentMgr: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgDocumentMgr?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfDocumentMgrs_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfDocumentMgrs_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e808u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface IEnumTfDocumentMgrsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgDocumentMgr: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e808u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e808u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfDocumentMgrsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfDocumentMgrsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfDocumentMgrsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfDocumentMgrsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfFunctionProviders_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfFunctionProviders_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfFunctionProviders_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfFunctionProviders_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfFunctionProviders(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfFunctionProviders_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, ppCmdobj: CPointer<*>?, pcFetch: CPointer<*>?): Int = checkHresult(abiIEnumTfFunctionProviders_4(ptr, ulCount, ppCmdobj, pcFetch))
    fun Next(ulCount: UInt, ppCmdobj: CValuesRef<*>?, pcFetch: CValuesRef<*>?): Int = memScoped { Next(ulCount, ppCmdobj?.getPointer(this), pcFetch?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfFunctionProviders_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfFunctionProviders_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4b24db0u, 0x990u, 0x11d3u, 0x8df000105a2799b5uL)
    }
}

interface IEnumTfFunctionProvidersImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, ppCmdobj: COpaquePointer?, pcFetch: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4b24db0u, 0x990u, 0x11d3u, 0x8df000105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4b24db0u, 0x990u, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfFunctionProvidersImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfFunctionProvidersImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfFunctionProvidersImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfFunctionProvidersImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfInputProcessorProfiles_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfInputProcessorProfiles_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfInputProcessorProfiles_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfInputProcessorProfiles_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfInputProcessorProfiles(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfInputProcessorProfiles_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, pProfile: CPointer<*>?, pcFetch: CPointer<*>?): Int = checkHresult(abiIEnumTfInputProcessorProfiles_4(ptr, ulCount, pProfile, pcFetch))
    fun Next(ulCount: UInt, pProfile: CValuesRef<*>?, pcFetch: CValuesRef<*>?): Int = memScoped { Next(ulCount, pProfile?.getPointer(this), pcFetch?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfInputProcessorProfiles_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfInputProcessorProfiles_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c6e74du, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)
    }
}

interface IEnumTfInputProcessorProfilesImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, pProfile: COpaquePointer?, pcFetch: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c6e74du, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71c6e74du, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfInputProcessorProfilesImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfInputProcessorProfilesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfInputProcessorProfilesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfInputProcessorProfilesImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfLangBarItems_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfLangBarItems_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfLangBarItems_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfLangBarItems_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfLangBarItems(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfLangBarItems_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, ppItem: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfLangBarItems_4(ptr, ulCount, ppItem, pcFetched))
    fun Next(ulCount: UInt, ppItem: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, ppItem?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfLangBarItems_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfLangBarItems_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x583f34d0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)
    }
}

interface IEnumTfLangBarItemsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, ppItem: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x583f34d0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x583f34d0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfLangBarItemsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfLangBarItemsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfLangBarItemsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfLangBarItemsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfLanguageProfiles_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfLanguageProfiles_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfLanguageProfiles_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfLanguageProfiles_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfLanguageProfiles(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfLanguageProfiles_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, pProfile: CPointer<*>?, pcFetch: CPointer<*>?): Int = checkHresult(abiIEnumTfLanguageProfiles_4(ptr, ulCount, pProfile, pcFetch))
    fun Next(ulCount: UInt, pProfile: CValuesRef<*>?, pcFetch: CValuesRef<*>?): Int = memScoped { Next(ulCount, pProfile?.getPointer(this), pcFetch?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfLanguageProfiles_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfLanguageProfiles_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d61bf11u, 0xac5fu, 0x42c8u, 0xa4cb931bcc28c744uL)
    }
}

interface IEnumTfLanguageProfilesImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, pProfile: COpaquePointer?, pcFetch: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d61bf11u, 0xac5fu, 0x42c8u, 0xa4cb931bcc28c744uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d61bf11u, 0xac5fu, 0x42c8u, 0xa4cb931bcc28c744uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfLanguageProfilesImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfLanguageProfilesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfLanguageProfilesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfLanguageProfilesImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfLatticeElements_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfLatticeElements_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfLatticeElements_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfLatticeElements_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfLatticeElements(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfLatticeElements_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgsElements: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfLatticeElements_4(ptr, ulCount, rgsElements, pcFetched))
    fun Next(ulCount: UInt, rgsElements: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgsElements?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfLatticeElements_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfLatticeElements_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56988052u, 0x47dau, 0x4a05u, 0x911ae3d941f17145uL)
    }
}

interface IEnumTfLatticeElementsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgsElements: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56988052u, 0x47dau, 0x4a05u, 0x911ae3d941f17145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56988052u, 0x47dau, 0x4a05u, 0x911ae3d941f17145uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfLatticeElementsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfLatticeElementsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfLatticeElementsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfLatticeElementsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfProperties_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfProperties_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfProperties_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfProperties_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfProperties_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, ppProp: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfProperties_4(ptr, ulCount, ppProp, pcFetched))
    fun Next(ulCount: UInt, ppProp: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, ppProp?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfProperties_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfProperties_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19188cb0u, 0xaca9u, 0x11d2u, 0xafc500105a2799b5uL)
    }
}

interface IEnumTfPropertiesImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, ppProp: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19188cb0u, 0xaca9u, 0x11d2u, 0xafc500105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19188cb0u, 0xaca9u, 0x11d2u, 0xafc500105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfPropertiesImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfPropertiesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfPropertiesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfPropertiesImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfPropertyValue_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfPropertyValue_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfPropertyValue_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfPropertyValue_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfPropertyValue(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfPropertyValue_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgValues: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfPropertyValue_4(ptr, ulCount, rgValues, pcFetched))
    fun Next(ulCount: UInt, rgValues: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgValues?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfPropertyValue_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfPropertyValue_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ed8981bu, 0x7c10u, 0x4d7du, 0x9fb3ab72e9c75f72uL)
    }
}

interface IEnumTfPropertyValueImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgValues: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ed8981bu, 0x7c10u, 0x4d7du, 0x9fb3ab72e9c75f72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ed8981bu, 0x7c10u, 0x4d7du, 0x9fb3ab72e9c75f72uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfPropertyValueImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfPropertyValueImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfPropertyValueImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfPropertyValueImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfRanges_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfRanges_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfRanges_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfRanges_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfRanges(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfRanges_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, ppRange: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfRanges_4(ptr, ulCount, ppRange, pcFetched))
    fun Next(ulCount: UInt, ppRange: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, ppRange?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfRanges_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfRanges_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf99d3f40u, 0x8e32u, 0x11d2u, 0xbf4600105a2799b5uL)
    }
}

interface IEnumTfRangesImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, ppRange: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf99d3f40u, 0x8e32u, 0x11d2u, 0xbf4600105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf99d3f40u, 0x8e32u, 0x11d2u, 0xbf4600105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfRangesImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfRangesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfRangesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfRangesImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumTfUIElements_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumTfUIElements_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTfUIElements_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTfUIElements_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumTfUIElements(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumTfUIElements_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, ppElement: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumTfUIElements_4(ptr, ulCount, ppElement, pcFetched))
    fun Next(ulCount: UInt, ppElement: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, ppElement?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumTfUIElements_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumTfUIElements_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x887aa91eu, 0xacbau, 0x4931u, 0x84da3c5208cf543fuL)
    }
}

interface IEnumTfUIElementsImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, ppElement: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x887aa91eu, 0xacbau, 0x4931u, 0x84da3c5208cf543fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x887aa91eu, 0xacbau, 0x4931u, 0x84da3c5208cf543fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTfUIElementsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTfUIElementsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTfUIElementsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTfUIElementsImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIInternalDocWrap_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInternalDocWrap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifyRevoke(): Int = checkHresult(abiIInternalDocWrap_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1aa6466u, 0x9db4u, 0x40bau, 0xbe0377c38e8e60b2uL)
    }
}

interface IInternalDocWrapImpl {
    fun NotifyRevoke(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1aa6466u, 0x9db4u, 0x40bau, 0xbe0377c38e8e60b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1aa6466u, 0x9db4u, 0x40bau, 0xbe0377c38e8e60b2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInternalDocWrapImpl).NotifyRevoke() } },
            ))
        }
    }
}

typealias INSERT_TEXT_AT_SELECTION_FLAGS = UInt

const val TF_IAS_NOQUERY: UInt = 0x1u

const val TF_IAS_QUERYONLY: UInt = 0x2u

const val TF_IAS_NO_DEFAULT_COMPOSITION: UInt = 0x80000000u

private fun abiISpeechCommandProvider_3(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpeechCommandProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ISpeechCommandProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumSpeechCommands(langid: UShort, ppEnum: CPointer<*>?): Int = checkHresult(abiISpeechCommandProvider_3(ptr, langid, ppEnum))
    fun EnumSpeechCommands(langid: UShort, ppEnum: CValuesRef<*>?): Int = memScoped { EnumSpeechCommands(langid, ppEnum?.getPointer(this)) }
    fun ProcessCommand(pszCommand: CPointer<*>?, cch: UInt, langid: UShort): Int = checkHresult(abiISpeechCommandProvider_4(ptr, pszCommand, cch, langid))
    fun ProcessCommand(pszCommand: CValuesRef<*>?, cch: UInt, langid: UShort): Int = memScoped { ProcessCommand(pszCommand?.getPointer(this), cch, langid) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e09d4cu, 0x586du, 0x435au, 0xb592c8a86691dec6uL)
    }
}

interface ISpeechCommandProviderImpl {
    fun EnumSpeechCommands(langid: UShort, ppEnum: COpaquePointer?): Int
    fun ProcessCommand(pszCommand: COpaquePointer?, cch: UInt, langid: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e09d4cu, 0x586du, 0x435au, 0xb592c8a86691dec6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38e09d4cu, 0x586du, 0x435au, 0xb592c8a86691dec6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ISpeechCommandProviderImpl).EnumSpeechCommands(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UShort -> implemented(self) { (it as ISpeechCommandProviderImpl).ProcessCommand(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITextStoreACP_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiITextStoreACP_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreACP_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP_7(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4))

private fun abiITextStoreACP_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiITextStoreACP_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreACP_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt(), address(a4), address(a5), a6.toInt(), address(a7), address(a8))

private fun abiITextStoreACP_11(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3), a4.toInt(), address(a5))

private fun abiITextStoreACP_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextStoreACP_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiITextStoreACP_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITextStoreACP_15(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3), address(a4))

private fun abiITextStoreACP_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiITextStoreACP_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiITextStoreACP_18(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITextStoreACP_19(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt())

private fun abiITextStoreACP_20(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt())

private fun abiITextStoreACP_21(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6), address(a7))

private fun abiITextStoreACP_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITextStoreACP_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiITextStoreACP_26(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3), address(a4))

private fun abiITextStoreACP_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreACP_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITextStoreACP(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseSink(riid: CPointer<*>?, punk: CPointer<*>?, dwMask: UInt): Int = checkHresult(abiITextStoreACP_3(ptr, riid, punk, dwMask))
    fun AdviseSink(riid: CValuesRef<*>?, punk: CValuesRef<*>?, dwMask: UInt): Int = memScoped { AdviseSink(riid?.getPointer(this), punk?.getPointer(this), dwMask) }
    fun UnadviseSink(punk: CPointer<*>?): Int = checkHresult(abiITextStoreACP_4(ptr, punk))
    fun UnadviseSink(punk: CValuesRef<*>?): Int = memScoped { UnadviseSink(punk?.getPointer(this)) }
    fun RequestLock(dwLockFlags: UInt, phrSession: CPointer<*>?): Int = checkHresult(abiITextStoreACP_5(ptr, dwLockFlags, phrSession))
    fun RequestLock(dwLockFlags: UInt, phrSession: CValuesRef<*>?): Int = memScoped { RequestLock(dwLockFlags, phrSession?.getPointer(this)) }
    fun GetStatus(pdcs: CPointer<*>?): Int = checkHresult(abiITextStoreACP_6(ptr, pdcs))
    fun GetStatus(pdcs: CValuesRef<*>?): Int = memScoped { GetStatus(pdcs?.getPointer(this)) }
    fun QueryInsert(acpTestStart: Int, acpTestEnd: Int, cch: UInt, pacpResultStart: CPointer<*>?, pacpResultEnd: CPointer<*>?): Int = checkHresult(abiITextStoreACP_7(ptr, acpTestStart, acpTestEnd, cch, pacpResultStart, pacpResultEnd))
    fun QueryInsert(acpTestStart: Int, acpTestEnd: Int, cch: UInt, pacpResultStart: CValuesRef<*>?, pacpResultEnd: CValuesRef<*>?): Int = memScoped { QueryInsert(acpTestStart, acpTestEnd, cch, pacpResultStart?.getPointer(this), pacpResultEnd?.getPointer(this)) }
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITextStoreACP_8(ptr, ulIndex, ulCount, pSelection, pcFetched))
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { GetSelection(ulIndex, ulCount, pSelection?.getPointer(this), pcFetched?.getPointer(this)) }
    fun SetSelection(ulCount: UInt, pSelection: CPointer<*>?): Int = checkHresult(abiITextStoreACP_9(ptr, ulCount, pSelection))
    fun SetSelection(ulCount: UInt, pSelection: CValuesRef<*>?): Int = memScoped { SetSelection(ulCount, pSelection?.getPointer(this)) }
    fun GetText(acpStart: Int, acpEnd: Int, pchPlain: CPointer<*>?, cchPlainReq: UInt, pcchPlainRet: CPointer<*>?, prgRunInfo: CPointer<*>?, cRunInfoReq: UInt, pcRunInfoRet: CPointer<*>?, pacpNext: CPointer<*>?): Int = checkHresult(abiITextStoreACP_10(ptr, acpStart, acpEnd, pchPlain, cchPlainReq, pcchPlainRet, prgRunInfo, cRunInfoReq, pcRunInfoRet, pacpNext))
    fun GetText(acpStart: Int, acpEnd: Int, pchPlain: CValuesRef<*>?, cchPlainReq: UInt, pcchPlainRet: CValuesRef<*>?, prgRunInfo: CValuesRef<*>?, cRunInfoReq: UInt, pcRunInfoRet: CValuesRef<*>?, pacpNext: CValuesRef<*>?): Int = memScoped { GetText(acpStart, acpEnd, pchPlain?.getPointer(this), cchPlainReq, pcchPlainRet?.getPointer(this), prgRunInfo?.getPointer(this), cRunInfoReq, pcRunInfoRet?.getPointer(this), pacpNext?.getPointer(this)) }
    fun SetText(dwFlags: UInt, acpStart: Int, acpEnd: Int, pchText: CPointer<*>?, cch: UInt, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP_11(ptr, dwFlags, acpStart, acpEnd, pchText, cch, pChange))
    fun SetText(dwFlags: UInt, acpStart: Int, acpEnd: Int, pchText: CValuesRef<*>?, cch: UInt, pChange: CValuesRef<*>?): Int = memScoped { SetText(dwFlags, acpStart, acpEnd, pchText?.getPointer(this), cch, pChange?.getPointer(this)) }
    fun GetFormattedText(acpStart: Int, acpEnd: Int, ppDataObject: CPointer<*>?): Int = checkHresult(abiITextStoreACP_12(ptr, acpStart, acpEnd, ppDataObject))
    fun GetFormattedText(acpStart: Int, acpEnd: Int, ppDataObject: CValuesRef<*>?): Int = memScoped { GetFormattedText(acpStart, acpEnd, ppDataObject?.getPointer(this)) }
    fun GetEmbedded(acpPos: Int, rguidService: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiITextStoreACP_13(ptr, acpPos, rguidService, riid, ppunk))
    fun GetEmbedded(acpPos: Int, rguidService: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetEmbedded(acpPos, rguidService?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun QueryInsertEmbedded(pguidService: CPointer<*>?, pFormatEtc: CPointer<*>?, pfInsertable: CPointer<*>?): Int = checkHresult(abiITextStoreACP_14(ptr, pguidService, pFormatEtc, pfInsertable))
    fun QueryInsertEmbedded(pguidService: CValuesRef<*>?, pFormatEtc: CValuesRef<*>?, pfInsertable: CValuesRef<*>?): Int = memScoped { QueryInsertEmbedded(pguidService?.getPointer(this), pFormatEtc?.getPointer(this), pfInsertable?.getPointer(this)) }
    fun InsertEmbedded(dwFlags: UInt, acpStart: Int, acpEnd: Int, pDataObject: CPointer<*>?, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP_15(ptr, dwFlags, acpStart, acpEnd, pDataObject, pChange))
    fun InsertEmbedded(dwFlags: UInt, acpStart: Int, acpEnd: Int, pDataObject: CValuesRef<*>?, pChange: CValuesRef<*>?): Int = memScoped { InsertEmbedded(dwFlags, acpStart, acpEnd, pDataObject?.getPointer(this), pChange?.getPointer(this)) }
    fun InsertTextAtSelection(dwFlags: UInt, pchText: CPointer<*>?, cch: UInt, pacpStart: CPointer<*>?, pacpEnd: CPointer<*>?, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP_16(ptr, dwFlags, pchText, cch, pacpStart, pacpEnd, pChange))
    fun InsertTextAtSelection(dwFlags: UInt, pchText: CValuesRef<*>?, cch: UInt, pacpStart: CValuesRef<*>?, pacpEnd: CValuesRef<*>?, pChange: CValuesRef<*>?): Int = memScoped { InsertTextAtSelection(dwFlags, pchText?.getPointer(this), cch, pacpStart?.getPointer(this), pacpEnd?.getPointer(this), pChange?.getPointer(this)) }
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: CPointer<*>?, pacpStart: CPointer<*>?, pacpEnd: CPointer<*>?, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP_17(ptr, dwFlags, pDataObject, pacpStart, pacpEnd, pChange))
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: CValuesRef<*>?, pacpStart: CValuesRef<*>?, pacpEnd: CValuesRef<*>?, pChange: CValuesRef<*>?): Int = memScoped { InsertEmbeddedAtSelection(dwFlags, pDataObject?.getPointer(this), pacpStart?.getPointer(this), pacpEnd?.getPointer(this), pChange?.getPointer(this)) }
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?): Int = checkHresult(abiITextStoreACP_18(ptr, dwFlags, cFilterAttrs, paFilterAttrs))
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?): Int = memScoped { RequestSupportedAttrs(dwFlags, cFilterAttrs, paFilterAttrs?.getPointer(this)) }
    fun RequestAttrsAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITextStoreACP_19(ptr, acpPos, cFilterAttrs, paFilterAttrs, dwFlags))
    fun RequestAttrsAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestAttrsAtPosition(acpPos, cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags) }
    fun RequestAttrsTransitioningAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITextStoreACP_20(ptr, acpPos, cFilterAttrs, paFilterAttrs, dwFlags))
    fun RequestAttrsTransitioningAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestAttrsTransitioningAtPosition(acpPos, cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags) }
    fun FindNextAttrTransition(acpStart: Int, acpHalt: Int, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt, pacpNext: CPointer<*>?, pfFound: CPointer<*>?, plFoundOffset: CPointer<*>?): Int = checkHresult(abiITextStoreACP_21(ptr, acpStart, acpHalt, cFilterAttrs, paFilterAttrs, dwFlags, pacpNext, pfFound, plFoundOffset))
    fun FindNextAttrTransition(acpStart: Int, acpHalt: Int, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt, pacpNext: CValuesRef<*>?, pfFound: CValuesRef<*>?, plFoundOffset: CValuesRef<*>?): Int = memScoped { FindNextAttrTransition(acpStart, acpHalt, cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags, pacpNext?.getPointer(this), pfFound?.getPointer(this), plFoundOffset?.getPointer(this)) }
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITextStoreACP_22(ptr, ulCount, paAttrVals, pcFetched))
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { RetrieveRequestedAttrs(ulCount, paAttrVals?.getPointer(this), pcFetched?.getPointer(this)) }
    fun GetEndACP(pacp: CPointer<*>?): Int = checkHresult(abiITextStoreACP_23(ptr, pacp))
    fun GetEndACP(pacp: CValuesRef<*>?): Int = memScoped { GetEndACP(pacp?.getPointer(this)) }
    fun GetActiveView(pvcView: CPointer<*>?): Int = checkHresult(abiITextStoreACP_24(ptr, pvcView))
    fun GetActiveView(pvcView: CValuesRef<*>?): Int = memScoped { GetActiveView(pvcView?.getPointer(this)) }
    fun GetACPFromPoint(vcView: UInt, ptScreen: CPointer<*>?, dwFlags: UInt, pacp: CPointer<*>?): Int = checkHresult(abiITextStoreACP_25(ptr, vcView, ptScreen, dwFlags, pacp))
    fun GetACPFromPoint(vcView: UInt, ptScreen: CValuesRef<*>?, dwFlags: UInt, pacp: CValuesRef<*>?): Int = memScoped { GetACPFromPoint(vcView, ptScreen?.getPointer(this), dwFlags, pacp?.getPointer(this)) }
    fun GetTextExt(vcView: UInt, acpStart: Int, acpEnd: Int, prc: CPointer<*>?, pfClipped: CPointer<*>?): Int = checkHresult(abiITextStoreACP_26(ptr, vcView, acpStart, acpEnd, prc, pfClipped))
    fun GetTextExt(vcView: UInt, acpStart: Int, acpEnd: Int, prc: CValuesRef<*>?, pfClipped: CValuesRef<*>?): Int = memScoped { GetTextExt(vcView, acpStart, acpEnd, prc?.getPointer(this), pfClipped?.getPointer(this)) }
    fun GetScreenExt(vcView: UInt, prc: CPointer<*>?): Int = checkHresult(abiITextStoreACP_27(ptr, vcView, prc))
    fun GetScreenExt(vcView: UInt, prc: CValuesRef<*>?): Int = memScoped { GetScreenExt(vcView, prc?.getPointer(this)) }
    fun GetWnd(vcView: UInt, phwnd: CPointer<*>?): Int = checkHresult(abiITextStoreACP_28(ptr, vcView, phwnd))
    fun GetWnd(vcView: UInt, phwnd: CValuesRef<*>?): Int = memScoped { GetWnd(vcView, phwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28888fe3u, 0xc2a0u, 0x483au, 0xa3ea8cb1ce51ff3duL)
    }
}

interface ITextStoreACPImpl {
    fun AdviseSink(riid: COpaquePointer?, punk: COpaquePointer?, dwMask: UInt): Int
    fun UnadviseSink(punk: COpaquePointer?): Int
    fun RequestLock(dwLockFlags: UInt, phrSession: COpaquePointer?): Int
    fun GetStatus(pdcs: COpaquePointer?): Int
    fun QueryInsert(acpTestStart: Int, acpTestEnd: Int, cch: UInt, pacpResultStart: COpaquePointer?, pacpResultEnd: COpaquePointer?): Int
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun SetSelection(ulCount: UInt, pSelection: COpaquePointer?): Int
    fun GetText(acpStart: Int, acpEnd: Int, pchPlain: COpaquePointer?, cchPlainReq: UInt, pcchPlainRet: COpaquePointer?, prgRunInfo: COpaquePointer?, cRunInfoReq: UInt, pcRunInfoRet: COpaquePointer?, pacpNext: COpaquePointer?): Int
    fun SetText(dwFlags: UInt, acpStart: Int, acpEnd: Int, pchText: COpaquePointer?, cch: UInt, pChange: COpaquePointer?): Int
    fun GetFormattedText(acpStart: Int, acpEnd: Int, ppDataObject: COpaquePointer?): Int
    fun GetEmbedded(acpPos: Int, rguidService: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun QueryInsertEmbedded(pguidService: COpaquePointer?, pFormatEtc: COpaquePointer?, pfInsertable: COpaquePointer?): Int
    fun InsertEmbedded(dwFlags: UInt, acpStart: Int, acpEnd: Int, pDataObject: COpaquePointer?, pChange: COpaquePointer?): Int
    fun InsertTextAtSelection(dwFlags: UInt, pchText: COpaquePointer?, cch: UInt, pacpStart: COpaquePointer?, pacpEnd: COpaquePointer?, pChange: COpaquePointer?): Int
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: COpaquePointer?, pacpStart: COpaquePointer?, pacpEnd: COpaquePointer?, pChange: COpaquePointer?): Int
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?): Int
    fun RequestAttrsAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt): Int
    fun RequestAttrsTransitioningAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt): Int
    fun FindNextAttrTransition(acpStart: Int, acpHalt: Int, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt, pacpNext: COpaquePointer?, pfFound: COpaquePointer?, plFoundOffset: COpaquePointer?): Int
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun GetEndACP(pacp: COpaquePointer?): Int
    fun GetActiveView(pvcView: COpaquePointer?): Int
    fun GetACPFromPoint(vcView: UInt, ptScreen: COpaquePointer?, dwFlags: UInt, pacp: COpaquePointer?): Int
    fun GetTextExt(vcView: UInt, acpStart: Int, acpEnd: Int, prc: COpaquePointer?, pfClipped: COpaquePointer?): Int
    fun GetScreenExt(vcView: UInt, prc: COpaquePointer?): Int
    fun GetWnd(vcView: UInt, phwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28888fe3u, 0xc2a0u, 0x483au, 0xa3ea8cb1ce51ff3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28888fe3u, 0xc2a0u, 0x483au, 0xa3ea8cb1ce51ff3duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITextStoreACPImpl).AdviseSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).UnadviseSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).RequestLock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).QueryInsert(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetSelection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).SetSelection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetText(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).SetText(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetFormattedText(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetEmbedded(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).QueryInsertEmbedded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).InsertEmbedded(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).InsertTextAtSelection(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).InsertEmbeddedAtSelection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).RequestSupportedAttrs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITextStoreACPImpl).RequestAttrsAtPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITextStoreACPImpl).RequestAttrsTransitioningAtPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).FindNextAttrTransition(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).RetrieveRequestedAttrs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetEndACP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetActiveView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetACPFromPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetTextExt(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetScreenExt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACPImpl).GetWnd(a0, a1) } },
            ))
        }
    }
}

private fun abiITextStoreACP2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiITextStoreACP2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP2_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreACP2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP2_7(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4))

private fun abiITextStoreACP2_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiITextStoreACP2_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreACP2_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt(), address(a4), address(a5), a6.toInt(), address(a7), address(a8))

private fun abiITextStoreACP2_11(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3), a4.toInt(), address(a5))

private fun abiITextStoreACP2_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextStoreACP2_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiITextStoreACP2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITextStoreACP2_15(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3), address(a4))

private fun abiITextStoreACP2_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiITextStoreACP2_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiITextStoreACP2_18(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITextStoreACP2_19(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt())

private fun abiITextStoreACP2_20(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt())

private fun abiITextStoreACP2_21(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6), address(a7))

private fun abiITextStoreACP2_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITextStoreACP2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACP2_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiITextStoreACP2_26(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3), address(a4))

private fun abiITextStoreACP2_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITextStoreACP2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseSink(riid: CPointer<*>?, punk: CPointer<*>?, dwMask: UInt): Int = checkHresult(abiITextStoreACP2_3(ptr, riid, punk, dwMask))
    fun AdviseSink(riid: CValuesRef<*>?, punk: CValuesRef<*>?, dwMask: UInt): Int = memScoped { AdviseSink(riid?.getPointer(this), punk?.getPointer(this), dwMask) }
    fun UnadviseSink(punk: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_4(ptr, punk))
    fun UnadviseSink(punk: CValuesRef<*>?): Int = memScoped { UnadviseSink(punk?.getPointer(this)) }
    fun RequestLock(dwLockFlags: UInt, phrSession: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_5(ptr, dwLockFlags, phrSession))
    fun RequestLock(dwLockFlags: UInt, phrSession: CValuesRef<*>?): Int = memScoped { RequestLock(dwLockFlags, phrSession?.getPointer(this)) }
    fun GetStatus(pdcs: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_6(ptr, pdcs))
    fun GetStatus(pdcs: CValuesRef<*>?): Int = memScoped { GetStatus(pdcs?.getPointer(this)) }
    fun QueryInsert(acpTestStart: Int, acpTestEnd: Int, cch: UInt, pacpResultStart: CPointer<*>?, pacpResultEnd: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_7(ptr, acpTestStart, acpTestEnd, cch, pacpResultStart, pacpResultEnd))
    fun QueryInsert(acpTestStart: Int, acpTestEnd: Int, cch: UInt, pacpResultStart: CValuesRef<*>?, pacpResultEnd: CValuesRef<*>?): Int = memScoped { QueryInsert(acpTestStart, acpTestEnd, cch, pacpResultStart?.getPointer(this), pacpResultEnd?.getPointer(this)) }
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_8(ptr, ulIndex, ulCount, pSelection, pcFetched))
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { GetSelection(ulIndex, ulCount, pSelection?.getPointer(this), pcFetched?.getPointer(this)) }
    fun SetSelection(ulCount: UInt, pSelection: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_9(ptr, ulCount, pSelection))
    fun SetSelection(ulCount: UInt, pSelection: CValuesRef<*>?): Int = memScoped { SetSelection(ulCount, pSelection?.getPointer(this)) }
    fun GetText(acpStart: Int, acpEnd: Int, pchPlain: CPointer<*>?, cchPlainReq: UInt, pcchPlainRet: CPointer<*>?, prgRunInfo: CPointer<*>?, cRunInfoReq: UInt, pcRunInfoRet: CPointer<*>?, pacpNext: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_10(ptr, acpStart, acpEnd, pchPlain, cchPlainReq, pcchPlainRet, prgRunInfo, cRunInfoReq, pcRunInfoRet, pacpNext))
    fun GetText(acpStart: Int, acpEnd: Int, pchPlain: CValuesRef<*>?, cchPlainReq: UInt, pcchPlainRet: CValuesRef<*>?, prgRunInfo: CValuesRef<*>?, cRunInfoReq: UInt, pcRunInfoRet: CValuesRef<*>?, pacpNext: CValuesRef<*>?): Int = memScoped { GetText(acpStart, acpEnd, pchPlain?.getPointer(this), cchPlainReq, pcchPlainRet?.getPointer(this), prgRunInfo?.getPointer(this), cRunInfoReq, pcRunInfoRet?.getPointer(this), pacpNext?.getPointer(this)) }
    fun SetText(dwFlags: UInt, acpStart: Int, acpEnd: Int, pchText: CPointer<*>?, cch: UInt, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_11(ptr, dwFlags, acpStart, acpEnd, pchText, cch, pChange))
    fun SetText(dwFlags: UInt, acpStart: Int, acpEnd: Int, pchText: CValuesRef<*>?, cch: UInt, pChange: CValuesRef<*>?): Int = memScoped { SetText(dwFlags, acpStart, acpEnd, pchText?.getPointer(this), cch, pChange?.getPointer(this)) }
    fun GetFormattedText(acpStart: Int, acpEnd: Int, ppDataObject: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_12(ptr, acpStart, acpEnd, ppDataObject))
    fun GetFormattedText(acpStart: Int, acpEnd: Int, ppDataObject: CValuesRef<*>?): Int = memScoped { GetFormattedText(acpStart, acpEnd, ppDataObject?.getPointer(this)) }
    fun GetEmbedded(acpPos: Int, rguidService: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_13(ptr, acpPos, rguidService, riid, ppunk))
    fun GetEmbedded(acpPos: Int, rguidService: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetEmbedded(acpPos, rguidService?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun QueryInsertEmbedded(pguidService: CPointer<*>?, pFormatEtc: CPointer<*>?, pfInsertable: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_14(ptr, pguidService, pFormatEtc, pfInsertable))
    fun QueryInsertEmbedded(pguidService: CValuesRef<*>?, pFormatEtc: CValuesRef<*>?, pfInsertable: CValuesRef<*>?): Int = memScoped { QueryInsertEmbedded(pguidService?.getPointer(this), pFormatEtc?.getPointer(this), pfInsertable?.getPointer(this)) }
    fun InsertEmbedded(dwFlags: UInt, acpStart: Int, acpEnd: Int, pDataObject: CPointer<*>?, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_15(ptr, dwFlags, acpStart, acpEnd, pDataObject, pChange))
    fun InsertEmbedded(dwFlags: UInt, acpStart: Int, acpEnd: Int, pDataObject: CValuesRef<*>?, pChange: CValuesRef<*>?): Int = memScoped { InsertEmbedded(dwFlags, acpStart, acpEnd, pDataObject?.getPointer(this), pChange?.getPointer(this)) }
    fun InsertTextAtSelection(dwFlags: UInt, pchText: CPointer<*>?, cch: UInt, pacpStart: CPointer<*>?, pacpEnd: CPointer<*>?, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_16(ptr, dwFlags, pchText, cch, pacpStart, pacpEnd, pChange))
    fun InsertTextAtSelection(dwFlags: UInt, pchText: CValuesRef<*>?, cch: UInt, pacpStart: CValuesRef<*>?, pacpEnd: CValuesRef<*>?, pChange: CValuesRef<*>?): Int = memScoped { InsertTextAtSelection(dwFlags, pchText?.getPointer(this), cch, pacpStart?.getPointer(this), pacpEnd?.getPointer(this), pChange?.getPointer(this)) }
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: CPointer<*>?, pacpStart: CPointer<*>?, pacpEnd: CPointer<*>?, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_17(ptr, dwFlags, pDataObject, pacpStart, pacpEnd, pChange))
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: CValuesRef<*>?, pacpStart: CValuesRef<*>?, pacpEnd: CValuesRef<*>?, pChange: CValuesRef<*>?): Int = memScoped { InsertEmbeddedAtSelection(dwFlags, pDataObject?.getPointer(this), pacpStart?.getPointer(this), pacpEnd?.getPointer(this), pChange?.getPointer(this)) }
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_18(ptr, dwFlags, cFilterAttrs, paFilterAttrs))
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?): Int = memScoped { RequestSupportedAttrs(dwFlags, cFilterAttrs, paFilterAttrs?.getPointer(this)) }
    fun RequestAttrsAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITextStoreACP2_19(ptr, acpPos, cFilterAttrs, paFilterAttrs, dwFlags))
    fun RequestAttrsAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestAttrsAtPosition(acpPos, cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags) }
    fun RequestAttrsTransitioningAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITextStoreACP2_20(ptr, acpPos, cFilterAttrs, paFilterAttrs, dwFlags))
    fun RequestAttrsTransitioningAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestAttrsTransitioningAtPosition(acpPos, cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags) }
    fun FindNextAttrTransition(acpStart: Int, acpHalt: Int, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt, pacpNext: CPointer<*>?, pfFound: CPointer<*>?, plFoundOffset: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_21(ptr, acpStart, acpHalt, cFilterAttrs, paFilterAttrs, dwFlags, pacpNext, pfFound, plFoundOffset))
    fun FindNextAttrTransition(acpStart: Int, acpHalt: Int, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt, pacpNext: CValuesRef<*>?, pfFound: CValuesRef<*>?, plFoundOffset: CValuesRef<*>?): Int = memScoped { FindNextAttrTransition(acpStart, acpHalt, cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags, pacpNext?.getPointer(this), pfFound?.getPointer(this), plFoundOffset?.getPointer(this)) }
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_22(ptr, ulCount, paAttrVals, pcFetched))
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { RetrieveRequestedAttrs(ulCount, paAttrVals?.getPointer(this), pcFetched?.getPointer(this)) }
    fun GetEndACP(pacp: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_23(ptr, pacp))
    fun GetEndACP(pacp: CValuesRef<*>?): Int = memScoped { GetEndACP(pacp?.getPointer(this)) }
    fun GetActiveView(pvcView: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_24(ptr, pvcView))
    fun GetActiveView(pvcView: CValuesRef<*>?): Int = memScoped { GetActiveView(pvcView?.getPointer(this)) }
    fun GetACPFromPoint(vcView: UInt, ptScreen: CPointer<*>?, dwFlags: UInt, pacp: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_25(ptr, vcView, ptScreen, dwFlags, pacp))
    fun GetACPFromPoint(vcView: UInt, ptScreen: CValuesRef<*>?, dwFlags: UInt, pacp: CValuesRef<*>?): Int = memScoped { GetACPFromPoint(vcView, ptScreen?.getPointer(this), dwFlags, pacp?.getPointer(this)) }
    fun GetTextExt(vcView: UInt, acpStart: Int, acpEnd: Int, prc: CPointer<*>?, pfClipped: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_26(ptr, vcView, acpStart, acpEnd, prc, pfClipped))
    fun GetTextExt(vcView: UInt, acpStart: Int, acpEnd: Int, prc: CValuesRef<*>?, pfClipped: CValuesRef<*>?): Int = memScoped { GetTextExt(vcView, acpStart, acpEnd, prc?.getPointer(this), pfClipped?.getPointer(this)) }
    fun GetScreenExt(vcView: UInt, prc: CPointer<*>?): Int = checkHresult(abiITextStoreACP2_27(ptr, vcView, prc))
    fun GetScreenExt(vcView: UInt, prc: CValuesRef<*>?): Int = memScoped { GetScreenExt(vcView, prc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf86ad89fu, 0x5fe4u, 0x4b8du, 0xbb9fef3797a84f1fuL)
    }
}

interface ITextStoreACP2Impl {
    fun AdviseSink(riid: COpaquePointer?, punk: COpaquePointer?, dwMask: UInt): Int
    fun UnadviseSink(punk: COpaquePointer?): Int
    fun RequestLock(dwLockFlags: UInt, phrSession: COpaquePointer?): Int
    fun GetStatus(pdcs: COpaquePointer?): Int
    fun QueryInsert(acpTestStart: Int, acpTestEnd: Int, cch: UInt, pacpResultStart: COpaquePointer?, pacpResultEnd: COpaquePointer?): Int
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun SetSelection(ulCount: UInt, pSelection: COpaquePointer?): Int
    fun GetText(acpStart: Int, acpEnd: Int, pchPlain: COpaquePointer?, cchPlainReq: UInt, pcchPlainRet: COpaquePointer?, prgRunInfo: COpaquePointer?, cRunInfoReq: UInt, pcRunInfoRet: COpaquePointer?, pacpNext: COpaquePointer?): Int
    fun SetText(dwFlags: UInt, acpStart: Int, acpEnd: Int, pchText: COpaquePointer?, cch: UInt, pChange: COpaquePointer?): Int
    fun GetFormattedText(acpStart: Int, acpEnd: Int, ppDataObject: COpaquePointer?): Int
    fun GetEmbedded(acpPos: Int, rguidService: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun QueryInsertEmbedded(pguidService: COpaquePointer?, pFormatEtc: COpaquePointer?, pfInsertable: COpaquePointer?): Int
    fun InsertEmbedded(dwFlags: UInt, acpStart: Int, acpEnd: Int, pDataObject: COpaquePointer?, pChange: COpaquePointer?): Int
    fun InsertTextAtSelection(dwFlags: UInt, pchText: COpaquePointer?, cch: UInt, pacpStart: COpaquePointer?, pacpEnd: COpaquePointer?, pChange: COpaquePointer?): Int
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: COpaquePointer?, pacpStart: COpaquePointer?, pacpEnd: COpaquePointer?, pChange: COpaquePointer?): Int
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?): Int
    fun RequestAttrsAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt): Int
    fun RequestAttrsTransitioningAtPosition(acpPos: Int, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt): Int
    fun FindNextAttrTransition(acpStart: Int, acpHalt: Int, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt, pacpNext: COpaquePointer?, pfFound: COpaquePointer?, plFoundOffset: COpaquePointer?): Int
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun GetEndACP(pacp: COpaquePointer?): Int
    fun GetActiveView(pvcView: COpaquePointer?): Int
    fun GetACPFromPoint(vcView: UInt, ptScreen: COpaquePointer?, dwFlags: UInt, pacp: COpaquePointer?): Int
    fun GetTextExt(vcView: UInt, acpStart: Int, acpEnd: Int, prc: COpaquePointer?, pfClipped: COpaquePointer?): Int
    fun GetScreenExt(vcView: UInt, prc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf86ad89fu, 0x5fe4u, 0x4b8du, 0xbb9fef3797a84f1fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf86ad89fu, 0x5fe4u, 0x4b8du, 0xbb9fef3797a84f1fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITextStoreACP2Impl).AdviseSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).UnadviseSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).RequestLock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).QueryInsert(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetSelection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).SetSelection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetText(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).SetText(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetFormattedText(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetEmbedded(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).QueryInsertEmbedded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).InsertEmbedded(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).InsertTextAtSelection(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).InsertEmbeddedAtSelection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).RequestSupportedAttrs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITextStoreACP2Impl).RequestAttrsAtPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITextStoreACP2Impl).RequestAttrsTransitioningAtPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).FindNextAttrTransition(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).RetrieveRequestedAttrs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetEndACP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetActiveView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetACPFromPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetTextExt(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACP2Impl).GetScreenExt(a0, a1) } },
            ))
        }
    }
}

private fun abiITextStoreACPEx_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CValue<platform.windows.RECT>, a3: UInt): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1, byValue(a2.getPointer(this), sizeOf<platform.windows.RECT>()), a3.toInt()) }

open class ITextStoreACPEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ScrollToRect(acpStart: Int, acpEnd: Int, rc: CValue<platform.windows.RECT>, dwPosition: UInt): Int = checkHresult(abiITextStoreACPEx_3(ptr, acpStart, acpEnd, rc, dwPosition))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2de3bc2u, 0x3d8eu, 0x11d3u, 0x81a9f753fbe61a00uL)
    }
}

interface ITextStoreACPExImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2de3bc2u, 0x3d8eu, 0x11d3u, 0x81a9f753fbe61a00uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2de3bc2u, 0x3d8eu, 0x11d3u, 0x81a9f753fbe61a00uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiITextStoreACPServices_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITextStoreACPServices_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITextStoreACPServices_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreACPServices_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class ITextStoreACPServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Serialize(pProp: CPointer<*>?, pRange: CPointer<*>?, pHdr: CPointer<*>?, pStream: CPointer<*>?): Int = checkHresult(abiITextStoreACPServices_3(ptr, pProp, pRange, pHdr, pStream))
    fun Serialize(pProp: CValuesRef<*>?, pRange: CValuesRef<*>?, pHdr: CValuesRef<*>?, pStream: CValuesRef<*>?): Int = memScoped { Serialize(pProp?.getPointer(this), pRange?.getPointer(this), pHdr?.getPointer(this), pStream?.getPointer(this)) }
    fun Unserialize(pProp: CPointer<*>?, pHdr: CPointer<*>?, pStream: CPointer<*>?, pLoader: CPointer<*>?): Int = checkHresult(abiITextStoreACPServices_4(ptr, pProp, pHdr, pStream, pLoader))
    fun Unserialize(pProp: CValuesRef<*>?, pHdr: CValuesRef<*>?, pStream: CValuesRef<*>?, pLoader: CValuesRef<*>?): Int = memScoped { Unserialize(pProp?.getPointer(this), pHdr?.getPointer(this), pStream?.getPointer(this), pLoader?.getPointer(this)) }
    fun ForceLoadProperty(pProp: CPointer<*>?): Int = checkHresult(abiITextStoreACPServices_5(ptr, pProp))
    fun ForceLoadProperty(pProp: CValuesRef<*>?): Int = memScoped { ForceLoadProperty(pProp?.getPointer(this)) }
    fun CreateRange(acpStart: Int, acpEnd: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextStoreACPServices_6(ptr, acpStart, acpEnd, ppRange))
    fun CreateRange(acpStart: Int, acpEnd: Int, ppRange: CValuesRef<*>?): Int = memScoped { CreateRange(acpStart, acpEnd, ppRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e901u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITextStoreACPServicesImpl {
    fun Serialize(pProp: COpaquePointer?, pRange: COpaquePointer?, pHdr: COpaquePointer?, pStream: COpaquePointer?): Int
    fun Unserialize(pProp: COpaquePointer?, pHdr: COpaquePointer?, pStream: COpaquePointer?, pLoader: COpaquePointer?): Int
    fun ForceLoadProperty(pProp: COpaquePointer?): Int
    fun CreateRange(acpStart: Int, acpEnd: Int, ppRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e901u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e901u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPServicesImpl).Serialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPServicesImpl).Unserialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreACPServicesImpl).ForceLoadProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreACPServicesImpl).CreateRange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITextStoreACPSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreACPSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextStoreACPSink_5(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiITextStoreACPSink_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextStoreACPSink_7(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiITextStoreACPSink_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextStoreACPSink_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextStoreACPSink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITextStoreACPSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTextChange(dwFlags: UInt, pChange: CPointer<*>?): Int = checkHresult(abiITextStoreACPSink_3(ptr, dwFlags, pChange))
    fun OnTextChange(dwFlags: UInt, pChange: CValuesRef<*>?): Int = memScoped { OnTextChange(dwFlags, pChange?.getPointer(this)) }
    fun OnSelectionChange(): Int = checkHresult(abiITextStoreACPSink_4(ptr))
    fun OnLayoutChange(lcode: Int, vcView: UInt): Int = checkHresult(abiITextStoreACPSink_5(ptr, lcode, vcView))
    fun OnStatusChange(dwFlags: UInt): Int = checkHresult(abiITextStoreACPSink_6(ptr, dwFlags))
    fun OnAttrsChange(acpStart: Int, acpEnd: Int, cAttrs: UInt, paAttrs: CPointer<*>?): Int = checkHresult(abiITextStoreACPSink_7(ptr, acpStart, acpEnd, cAttrs, paAttrs))
    fun OnAttrsChange(acpStart: Int, acpEnd: Int, cAttrs: UInt, paAttrs: CValuesRef<*>?): Int = memScoped { OnAttrsChange(acpStart, acpEnd, cAttrs, paAttrs?.getPointer(this)) }
    fun OnLockGranted(dwLockFlags: UInt): Int = checkHresult(abiITextStoreACPSink_8(ptr, dwLockFlags))
    fun OnStartEditTransaction(): Int = checkHresult(abiITextStoreACPSink_9(ptr))
    fun OnEndEditTransaction(): Int = checkHresult(abiITextStoreACPSink_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22d44c94u, 0xa419u, 0x4542u, 0xa272ae26093ececfuL)
    }
}

interface ITextStoreACPSinkImpl {
    fun OnTextChange(dwFlags: UInt, pChange: COpaquePointer?): Int
    fun OnSelectionChange(): Int
    fun OnLayoutChange(lcode: Int, vcView: UInt): Int
    fun OnStatusChange(dwFlags: UInt): Int
    fun OnAttrsChange(acpStart: Int, acpEnd: Int, cAttrs: UInt, paAttrs: COpaquePointer?): Int
    fun OnLockGranted(dwLockFlags: UInt): Int
    fun OnStartEditTransaction(): Int
    fun OnEndEditTransaction(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22d44c94u, 0xa419u, 0x4542u, 0xa272ae26093ececfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22d44c94u, 0xa419u, 0x4542u, 0xa272ae26093ececfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkImpl).OnTextChange(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkImpl).OnSelectionChange() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITextStoreACPSinkImpl).OnLayoutChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreACPSinkImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkImpl).OnAttrsChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreACPSinkImpl).OnLockGranted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkImpl).OnStartEditTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkImpl).OnEndEditTransaction() } },
            ))
        }
    }
}

private fun abiITextStoreACPSinkEx_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITextStoreACPSinkEx(ptr: COpaquePointer) : ITextStoreACPSink(ptr) {
    fun OnDisconnect(): Int = checkHresult(abiITextStoreACPSinkEx_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bdf9464u, 0x41e2u, 0x43e3u, 0x950ca6865ba25cd4uL)
    }
}

interface ITextStoreACPSinkExImpl : ITextStoreACPSinkImpl {
    fun OnDisconnect(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bdf9464u, 0x41e2u, 0x43e3u, 0x950ca6865ba25cd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2bdf9464u, 0x41e2u, 0x43e3u, 0x950ca6865ba25cd4uL), guidOf(0x22d44c94u, 0xa419u, 0x4542u, 0xa272ae26093ececfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnTextChange(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnSelectionChange() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnLayoutChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnAttrsChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnLockGranted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnStartEditTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnEndEditTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreACPSinkExImpl).OnDisconnect() } },
            ))
        }
    }
}

private fun abiITextStoreAnchor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiITextStoreAnchor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreAnchor_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreAnchor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreAnchor_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiITextStoreAnchor_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiITextStoreAnchor_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreAnchor_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), a6)

private fun abiITextStoreAnchor_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt())

private fun abiITextStoreAnchor_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITextStoreAnchor_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiITextStoreAnchor_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiITextStoreAnchor_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITextStoreAnchor_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiITextStoreAnchor_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiITextStoreAnchor_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiITextStoreAnchor_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITextStoreAnchor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreAnchor_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreAnchor_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoreAnchor_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiITextStoreAnchor_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiITextStoreAnchor_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreAnchor_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextStoreAnchor_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITextStoreAnchor_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiITextStoreAnchor_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class ITextStoreAnchor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseSink(riid: CPointer<*>?, punk: CPointer<*>?, dwMask: UInt): Int = checkHresult(abiITextStoreAnchor_3(ptr, riid, punk, dwMask))
    fun AdviseSink(riid: CValuesRef<*>?, punk: CValuesRef<*>?, dwMask: UInt): Int = memScoped { AdviseSink(riid?.getPointer(this), punk?.getPointer(this), dwMask) }
    fun UnadviseSink(punk: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_4(ptr, punk))
    fun UnadviseSink(punk: CValuesRef<*>?): Int = memScoped { UnadviseSink(punk?.getPointer(this)) }
    fun RequestLock(dwLockFlags: UInt, phrSession: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_5(ptr, dwLockFlags, phrSession))
    fun RequestLock(dwLockFlags: UInt, phrSession: CValuesRef<*>?): Int = memScoped { RequestLock(dwLockFlags, phrSession?.getPointer(this)) }
    fun GetStatus(pdcs: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_6(ptr, pdcs))
    fun GetStatus(pdcs: CValuesRef<*>?): Int = memScoped { GetStatus(pdcs?.getPointer(this)) }
    fun QueryInsert(paTestStart: CPointer<*>?, paTestEnd: CPointer<*>?, cch: UInt, ppaResultStart: CPointer<*>?, ppaResultEnd: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_7(ptr, paTestStart, paTestEnd, cch, ppaResultStart, ppaResultEnd))
    fun QueryInsert(paTestStart: CValuesRef<*>?, paTestEnd: CValuesRef<*>?, cch: UInt, ppaResultStart: CValuesRef<*>?, ppaResultEnd: CValuesRef<*>?): Int = memScoped { QueryInsert(paTestStart?.getPointer(this), paTestEnd?.getPointer(this), cch, ppaResultStart?.getPointer(this), ppaResultEnd?.getPointer(this)) }
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_8(ptr, ulIndex, ulCount, pSelection, pcFetched))
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { GetSelection(ulIndex, ulCount, pSelection?.getPointer(this), pcFetched?.getPointer(this)) }
    fun SetSelection(ulCount: UInt, pSelection: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_9(ptr, ulCount, pSelection))
    fun SetSelection(ulCount: UInt, pSelection: CValuesRef<*>?): Int = memScoped { SetSelection(ulCount, pSelection?.getPointer(this)) }
    fun GetText(dwFlags: UInt, paStart: CPointer<*>?, paEnd: CPointer<*>?, pchText: CPointer<*>?, cchReq: UInt, pcch: CPointer<*>?, fUpdateAnchor: Int): Int = checkHresult(abiITextStoreAnchor_10(ptr, dwFlags, paStart, paEnd, pchText, cchReq, pcch, fUpdateAnchor))
    fun GetText(dwFlags: UInt, paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?, pchText: CValuesRef<*>?, cchReq: UInt, pcch: CValuesRef<*>?, fUpdateAnchor: Int): Int = memScoped { GetText(dwFlags, paStart?.getPointer(this), paEnd?.getPointer(this), pchText?.getPointer(this), cchReq, pcch?.getPointer(this), fUpdateAnchor) }
    fun SetText(dwFlags: UInt, paStart: CPointer<*>?, paEnd: CPointer<*>?, pchText: CPointer<*>?, cch: UInt): Int = checkHresult(abiITextStoreAnchor_11(ptr, dwFlags, paStart, paEnd, pchText, cch))
    fun SetText(dwFlags: UInt, paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?, pchText: CValuesRef<*>?, cch: UInt): Int = memScoped { SetText(dwFlags, paStart?.getPointer(this), paEnd?.getPointer(this), pchText?.getPointer(this), cch) }
    fun GetFormattedText(paStart: CPointer<*>?, paEnd: CPointer<*>?, ppDataObject: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_12(ptr, paStart, paEnd, ppDataObject))
    fun GetFormattedText(paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?, ppDataObject: CValuesRef<*>?): Int = memScoped { GetFormattedText(paStart?.getPointer(this), paEnd?.getPointer(this), ppDataObject?.getPointer(this)) }
    fun GetEmbedded(dwFlags: UInt, paPos: CPointer<*>?, rguidService: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_13(ptr, dwFlags, paPos, rguidService, riid, ppunk))
    fun GetEmbedded(dwFlags: UInt, paPos: CValuesRef<*>?, rguidService: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetEmbedded(dwFlags, paPos?.getPointer(this), rguidService?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun InsertEmbedded(dwFlags: UInt, paStart: CPointer<*>?, paEnd: CPointer<*>?, pDataObject: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_14(ptr, dwFlags, paStart, paEnd, pDataObject))
    fun InsertEmbedded(dwFlags: UInt, paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?, pDataObject: CValuesRef<*>?): Int = memScoped { InsertEmbedded(dwFlags, paStart?.getPointer(this), paEnd?.getPointer(this), pDataObject?.getPointer(this)) }
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_15(ptr, dwFlags, cFilterAttrs, paFilterAttrs))
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?): Int = memScoped { RequestSupportedAttrs(dwFlags, cFilterAttrs, paFilterAttrs?.getPointer(this)) }
    fun RequestAttrsAtPosition(paPos: CPointer<*>?, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITextStoreAnchor_16(ptr, paPos, cFilterAttrs, paFilterAttrs, dwFlags))
    fun RequestAttrsAtPosition(paPos: CValuesRef<*>?, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestAttrsAtPosition(paPos?.getPointer(this), cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags) }
    fun RequestAttrsTransitioningAtPosition(paPos: CPointer<*>?, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITextStoreAnchor_17(ptr, paPos, cFilterAttrs, paFilterAttrs, dwFlags))
    fun RequestAttrsTransitioningAtPosition(paPos: CValuesRef<*>?, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestAttrsTransitioningAtPosition(paPos?.getPointer(this), cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags) }
    fun FindNextAttrTransition(paStart: CPointer<*>?, paHalt: CPointer<*>?, cFilterAttrs: UInt, paFilterAttrs: CPointer<*>?, dwFlags: UInt, pfFound: CPointer<*>?, plFoundOffset: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_18(ptr, paStart, paHalt, cFilterAttrs, paFilterAttrs, dwFlags, pfFound, plFoundOffset))
    fun FindNextAttrTransition(paStart: CValuesRef<*>?, paHalt: CValuesRef<*>?, cFilterAttrs: UInt, paFilterAttrs: CValuesRef<*>?, dwFlags: UInt, pfFound: CValuesRef<*>?, plFoundOffset: CValuesRef<*>?): Int = memScoped { FindNextAttrTransition(paStart?.getPointer(this), paHalt?.getPointer(this), cFilterAttrs, paFilterAttrs?.getPointer(this), dwFlags, pfFound?.getPointer(this), plFoundOffset?.getPointer(this)) }
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_19(ptr, ulCount, paAttrVals, pcFetched))
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { RetrieveRequestedAttrs(ulCount, paAttrVals?.getPointer(this), pcFetched?.getPointer(this)) }
    fun GetStart(ppaStart: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_20(ptr, ppaStart))
    fun GetStart(ppaStart: CValuesRef<*>?): Int = memScoped { GetStart(ppaStart?.getPointer(this)) }
    fun GetEnd(ppaEnd: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_21(ptr, ppaEnd))
    fun GetEnd(ppaEnd: CValuesRef<*>?): Int = memScoped { GetEnd(ppaEnd?.getPointer(this)) }
    fun GetActiveView(pvcView: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_22(ptr, pvcView))
    fun GetActiveView(pvcView: CValuesRef<*>?): Int = memScoped { GetActiveView(pvcView?.getPointer(this)) }
    fun GetAnchorFromPoint(vcView: UInt, ptScreen: CPointer<*>?, dwFlags: UInt, ppaSite: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_23(ptr, vcView, ptScreen, dwFlags, ppaSite))
    fun GetAnchorFromPoint(vcView: UInt, ptScreen: CValuesRef<*>?, dwFlags: UInt, ppaSite: CValuesRef<*>?): Int = memScoped { GetAnchorFromPoint(vcView, ptScreen?.getPointer(this), dwFlags, ppaSite?.getPointer(this)) }
    fun GetTextExt(vcView: UInt, paStart: CPointer<*>?, paEnd: CPointer<*>?, prc: CPointer<*>?, pfClipped: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_24(ptr, vcView, paStart, paEnd, prc, pfClipped))
    fun GetTextExt(vcView: UInt, paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?, prc: CValuesRef<*>?, pfClipped: CValuesRef<*>?): Int = memScoped { GetTextExt(vcView, paStart?.getPointer(this), paEnd?.getPointer(this), prc?.getPointer(this), pfClipped?.getPointer(this)) }
    fun GetScreenExt(vcView: UInt, prc: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_25(ptr, vcView, prc))
    fun GetScreenExt(vcView: UInt, prc: CValuesRef<*>?): Int = memScoped { GetScreenExt(vcView, prc?.getPointer(this)) }
    fun GetWnd(vcView: UInt, phwnd: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_26(ptr, vcView, phwnd))
    fun GetWnd(vcView: UInt, phwnd: CValuesRef<*>?): Int = memScoped { GetWnd(vcView, phwnd?.getPointer(this)) }
    fun QueryInsertEmbedded(pguidService: CPointer<*>?, pFormatEtc: CPointer<*>?, pfInsertable: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_27(ptr, pguidService, pFormatEtc, pfInsertable))
    fun QueryInsertEmbedded(pguidService: CValuesRef<*>?, pFormatEtc: CValuesRef<*>?, pfInsertable: CValuesRef<*>?): Int = memScoped { QueryInsertEmbedded(pguidService?.getPointer(this), pFormatEtc?.getPointer(this), pfInsertable?.getPointer(this)) }
    fun InsertTextAtSelection(dwFlags: UInt, pchText: CPointer<*>?, cch: UInt, ppaStart: CPointer<*>?, ppaEnd: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_28(ptr, dwFlags, pchText, cch, ppaStart, ppaEnd))
    fun InsertTextAtSelection(dwFlags: UInt, pchText: CValuesRef<*>?, cch: UInt, ppaStart: CValuesRef<*>?, ppaEnd: CValuesRef<*>?): Int = memScoped { InsertTextAtSelection(dwFlags, pchText?.getPointer(this), cch, ppaStart?.getPointer(this), ppaEnd?.getPointer(this)) }
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: CPointer<*>?, ppaStart: CPointer<*>?, ppaEnd: CPointer<*>?): Int = checkHresult(abiITextStoreAnchor_29(ptr, dwFlags, pDataObject, ppaStart, ppaEnd))
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: CValuesRef<*>?, ppaStart: CValuesRef<*>?, ppaEnd: CValuesRef<*>?): Int = memScoped { InsertEmbeddedAtSelection(dwFlags, pDataObject?.getPointer(this), ppaStart?.getPointer(this), ppaEnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b2077b0u, 0x5f18u, 0x4decu, 0xbee93cc722f5dfe0uL)
    }
}

interface ITextStoreAnchorImpl {
    fun AdviseSink(riid: COpaquePointer?, punk: COpaquePointer?, dwMask: UInt): Int
    fun UnadviseSink(punk: COpaquePointer?): Int
    fun RequestLock(dwLockFlags: UInt, phrSession: COpaquePointer?): Int
    fun GetStatus(pdcs: COpaquePointer?): Int
    fun QueryInsert(paTestStart: COpaquePointer?, paTestEnd: COpaquePointer?, cch: UInt, ppaResultStart: COpaquePointer?, ppaResultEnd: COpaquePointer?): Int
    fun GetSelection(ulIndex: UInt, ulCount: UInt, pSelection: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun SetSelection(ulCount: UInt, pSelection: COpaquePointer?): Int
    fun GetText(dwFlags: UInt, paStart: COpaquePointer?, paEnd: COpaquePointer?, pchText: COpaquePointer?, cchReq: UInt, pcch: COpaquePointer?, fUpdateAnchor: Int): Int
    fun SetText(dwFlags: UInt, paStart: COpaquePointer?, paEnd: COpaquePointer?, pchText: COpaquePointer?, cch: UInt): Int
    fun GetFormattedText(paStart: COpaquePointer?, paEnd: COpaquePointer?, ppDataObject: COpaquePointer?): Int
    fun GetEmbedded(dwFlags: UInt, paPos: COpaquePointer?, rguidService: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun InsertEmbedded(dwFlags: UInt, paStart: COpaquePointer?, paEnd: COpaquePointer?, pDataObject: COpaquePointer?): Int
    fun RequestSupportedAttrs(dwFlags: UInt, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?): Int
    fun RequestAttrsAtPosition(paPos: COpaquePointer?, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt): Int
    fun RequestAttrsTransitioningAtPosition(paPos: COpaquePointer?, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt): Int
    fun FindNextAttrTransition(paStart: COpaquePointer?, paHalt: COpaquePointer?, cFilterAttrs: UInt, paFilterAttrs: COpaquePointer?, dwFlags: UInt, pfFound: COpaquePointer?, plFoundOffset: COpaquePointer?): Int
    fun RetrieveRequestedAttrs(ulCount: UInt, paAttrVals: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun GetStart(ppaStart: COpaquePointer?): Int
    fun GetEnd(ppaEnd: COpaquePointer?): Int
    fun GetActiveView(pvcView: COpaquePointer?): Int
    fun GetAnchorFromPoint(vcView: UInt, ptScreen: COpaquePointer?, dwFlags: UInt, ppaSite: COpaquePointer?): Int
    fun GetTextExt(vcView: UInt, paStart: COpaquePointer?, paEnd: COpaquePointer?, prc: COpaquePointer?, pfClipped: COpaquePointer?): Int
    fun GetScreenExt(vcView: UInt, prc: COpaquePointer?): Int
    fun GetWnd(vcView: UInt, phwnd: COpaquePointer?): Int
    fun QueryInsertEmbedded(pguidService: COpaquePointer?, pFormatEtc: COpaquePointer?, pfInsertable: COpaquePointer?): Int
    fun InsertTextAtSelection(dwFlags: UInt, pchText: COpaquePointer?, cch: UInt, ppaStart: COpaquePointer?, ppaEnd: COpaquePointer?): Int
    fun InsertEmbeddedAtSelection(dwFlags: UInt, pDataObject: COpaquePointer?, ppaStart: COpaquePointer?, ppaEnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b2077b0u, 0x5f18u, 0x4decu, 0xbee93cc722f5dfe0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b2077b0u, 0x5f18u, 0x4decu, 0xbee93cc722f5dfe0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITextStoreAnchorImpl).AdviseSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).UnadviseSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).RequestLock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).QueryInsert(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetSelection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).SetSelection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: Int -> implemented(self) { (it as ITextStoreAnchorImpl).GetText(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ITextStoreAnchorImpl).SetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetFormattedText(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetEmbedded(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).InsertEmbedded(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).RequestSupportedAttrs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITextStoreAnchorImpl).RequestAttrsAtPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITextStoreAnchorImpl).RequestAttrsTransitioningAtPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).FindNextAttrTransition(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).RetrieveRequestedAttrs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetActiveView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetAnchorFromPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetTextExt(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetScreenExt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).GetWnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).QueryInsertEmbedded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).InsertTextAtSelection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorImpl).InsertEmbeddedAtSelection(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITextStoreAnchorEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<platform.windows.RECT>, a3: UInt): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<platform.windows.RECT>()), a3.toInt()) }

open class ITextStoreAnchorEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ScrollToRect(pStart: CPointer<*>?, pEnd: CPointer<*>?, rc: CValue<platform.windows.RECT>, dwPosition: UInt): Int = checkHresult(abiITextStoreAnchorEx_3(ptr, pStart, pEnd, rc, dwPosition))
    fun ScrollToRect(pStart: CValuesRef<*>?, pEnd: CValuesRef<*>?, rc: CValue<platform.windows.RECT>, dwPosition: UInt): Int = memScoped { ScrollToRect(pStart?.getPointer(this), pEnd?.getPointer(this), rc, dwPosition) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2de3bc1u, 0x3d8eu, 0x11d3u, 0x81a9f753fbe61a00uL)
    }
}

interface ITextStoreAnchorExImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2de3bc1u, 0x3d8eu, 0x11d3u, 0x81a9f753fbe61a00uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2de3bc1u, 0x3d8eu, 0x11d3u, 0x81a9f753fbe61a00uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiITextStoreAnchorSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITextStoreAnchorSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextStoreAnchorSink_5(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiITextStoreAnchorSink_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextStoreAnchorSink_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiITextStoreAnchorSink_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextStoreAnchorSink_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextStoreAnchorSink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITextStoreAnchorSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTextChange(dwFlags: UInt, paStart: CPointer<*>?, paEnd: CPointer<*>?): Int = checkHresult(abiITextStoreAnchorSink_3(ptr, dwFlags, paStart, paEnd))
    fun OnTextChange(dwFlags: UInt, paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?): Int = memScoped { OnTextChange(dwFlags, paStart?.getPointer(this), paEnd?.getPointer(this)) }
    fun OnSelectionChange(): Int = checkHresult(abiITextStoreAnchorSink_4(ptr))
    fun OnLayoutChange(lcode: Int, vcView: UInt): Int = checkHresult(abiITextStoreAnchorSink_5(ptr, lcode, vcView))
    fun OnStatusChange(dwFlags: UInt): Int = checkHresult(abiITextStoreAnchorSink_6(ptr, dwFlags))
    fun OnAttrsChange(paStart: CPointer<*>?, paEnd: CPointer<*>?, cAttrs: UInt, paAttrs: CPointer<*>?): Int = checkHresult(abiITextStoreAnchorSink_7(ptr, paStart, paEnd, cAttrs, paAttrs))
    fun OnAttrsChange(paStart: CValuesRef<*>?, paEnd: CValuesRef<*>?, cAttrs: UInt, paAttrs: CValuesRef<*>?): Int = memScoped { OnAttrsChange(paStart?.getPointer(this), paEnd?.getPointer(this), cAttrs, paAttrs?.getPointer(this)) }
    fun OnLockGranted(dwLockFlags: UInt): Int = checkHresult(abiITextStoreAnchorSink_8(ptr, dwLockFlags))
    fun OnStartEditTransaction(): Int = checkHresult(abiITextStoreAnchorSink_9(ptr))
    fun OnEndEditTransaction(): Int = checkHresult(abiITextStoreAnchorSink_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e905u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITextStoreAnchorSinkImpl {
    fun OnTextChange(dwFlags: UInt, paStart: COpaquePointer?, paEnd: COpaquePointer?): Int
    fun OnSelectionChange(): Int
    fun OnLayoutChange(lcode: Int, vcView: UInt): Int
    fun OnStatusChange(dwFlags: UInt): Int
    fun OnAttrsChange(paStart: COpaquePointer?, paEnd: COpaquePointer?, cAttrs: UInt, paAttrs: COpaquePointer?): Int
    fun OnLockGranted(dwLockFlags: UInt): Int
    fun OnStartEditTransaction(): Int
    fun OnEndEditTransaction(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e905u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e905u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnTextChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnSelectionChange() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnLayoutChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnAttrsChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnLockGranted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnStartEditTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreAnchorSinkImpl).OnEndEditTransaction() } },
            ))
        }
    }
}

private fun abiITextStoreSinkAnchorEx_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITextStoreSinkAnchorEx(ptr: COpaquePointer) : ITextStoreAnchorSink(ptr) {
    fun OnDisconnect(): Int = checkHresult(abiITextStoreSinkAnchorEx_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25642426u, 0x28du, 0x4474u, 0x977b111bb114fe3euL)
    }
}

interface ITextStoreSinkAnchorExImpl : ITextStoreAnchorSinkImpl {
    fun OnDisconnect(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25642426u, 0x28du, 0x4474u, 0x977b111bb114fe3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25642426u, 0x28du, 0x4474u, 0x977b111bb114fe3euL), guidOf(0xaa80e905u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnTextChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnSelectionChange() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnLayoutChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnAttrsChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnLockGranted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnStartEditTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnEndEditTransaction() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStoreSinkAnchorExImpl).OnDisconnect() } },
            ))
        }
    }
}

private fun abiITfActiveLanguageProfileNotifySink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class ITfActiveLanguageProfileNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnActivated(clsid: CPointer<*>?, guidProfile: CPointer<*>?, fActivated: Int): Int = checkHresult(abiITfActiveLanguageProfileNotifySink_3(ptr, clsid, guidProfile, fActivated))
    fun OnActivated(clsid: CValuesRef<*>?, guidProfile: CValuesRef<*>?, fActivated: Int): Int = memScoped { OnActivated(clsid?.getPointer(this), guidProfile?.getPointer(this), fActivated) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb246cb75u, 0xa93eu, 0x4652u, 0xbf8cb3fe0cfd7e57uL)
    }
}

interface ITfActiveLanguageProfileNotifySinkImpl {
    fun OnActivated(clsid: COpaquePointer?, guidProfile: COpaquePointer?, fActivated: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb246cb75u, 0xa93eu, 0x4652u, 0xbf8cb3fe0cfd7e57uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb246cb75u, 0xa93eu, 0x4652u, 0xbf8cb3fe0cfd7e57uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfActiveLanguageProfileNotifySinkImpl).OnActivated(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfCandidateList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateList_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfCandidateList_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateList_6(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

open class ITfCandidateList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumCandidates(ppEnum: CPointer<*>?): Int = checkHresult(abiITfCandidateList_3(ptr, ppEnum))
    fun EnumCandidates(ppEnum: CValuesRef<*>?): Int = memScoped { EnumCandidates(ppEnum?.getPointer(this)) }
    fun GetCandidate(nIndex: UInt, ppCand: CPointer<*>?): Int = checkHresult(abiITfCandidateList_4(ptr, nIndex, ppCand))
    fun GetCandidate(nIndex: UInt, ppCand: CValuesRef<*>?): Int = memScoped { GetCandidate(nIndex, ppCand?.getPointer(this)) }
    fun GetCandidateNum(pnCnt: CPointer<*>?): Int = checkHresult(abiITfCandidateList_5(ptr, pnCnt))
    fun GetCandidateNum(pnCnt: CValuesRef<*>?): Int = memScoped { GetCandidateNum(pnCnt?.getPointer(this)) }
    fun SetResult(nIndex: UInt, imcr: Int): Int = checkHresult(abiITfCandidateList_6(ptr, nIndex, imcr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3ad50fbu, 0x9bdbu, 0x49e3u, 0xa8436c76520fbf5duL)
    }
}

interface ITfCandidateListImpl {
    fun EnumCandidates(ppEnum: COpaquePointer?): Int
    fun GetCandidate(nIndex: UInt, ppCand: COpaquePointer?): Int
    fun GetCandidateNum(pnCnt: COpaquePointer?): Int
    fun SetResult(nIndex: UInt, imcr: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3ad50fbu, 0x9bdbu, 0x49e3u, 0xa8436c76520fbf5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3ad50fbu, 0x9bdbu, 0x49e3u, 0xa8436c76520fbf5duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListImpl).EnumCandidates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCandidateListImpl).GetCandidate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListImpl).GetCandidateNum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ITfCandidateListImpl).SetResult(a0, a1) } },
            ))
        }
    }
}

private fun abiITfCandidateListUIElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateListUIElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateListUIElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateListUIElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateListUIElement_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfCandidateListUIElement_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITfCandidateListUIElement_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITfCandidateListUIElement_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfCandidateListUIElement(ptr: COpaquePointer) : ITfUIElement(ptr) {
    fun GetUpdatedFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_7(ptr, pdwFlags))
    fun GetUpdatedFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetUpdatedFlags(pdwFlags?.getPointer(this)) }
    fun GetDocumentMgr(ppdim: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_8(ptr, ppdim))
    fun GetDocumentMgr(ppdim: CValuesRef<*>?): Int = memScoped { GetDocumentMgr(ppdim?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_9(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }
    fun GetSelection(puIndex: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_10(ptr, puIndex))
    fun GetSelection(puIndex: CValuesRef<*>?): Int = memScoped { GetSelection(puIndex?.getPointer(this)) }
    fun GetString(uIndex: UInt, pstr: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_11(ptr, uIndex, pstr))
    fun GetString(uIndex: UInt, pstr: CValuesRef<*>?): Int = memScoped { GetString(uIndex, pstr?.getPointer(this)) }
    fun GetPageIndex(pIndex: CPointer<*>?, uSize: UInt, puPageCnt: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_12(ptr, pIndex, uSize, puPageCnt))
    fun GetPageIndex(pIndex: CValuesRef<*>?, uSize: UInt, puPageCnt: CValuesRef<*>?): Int = memScoped { GetPageIndex(pIndex?.getPointer(this), uSize, puPageCnt?.getPointer(this)) }
    fun SetPageIndex(pIndex: CPointer<*>?, uPageCnt: UInt): Int = checkHresult(abiITfCandidateListUIElement_13(ptr, pIndex, uPageCnt))
    fun SetPageIndex(pIndex: CValuesRef<*>?, uPageCnt: UInt): Int = memScoped { SetPageIndex(pIndex?.getPointer(this), uPageCnt) }
    fun GetCurrentPage(puPage: CPointer<*>?): Int = checkHresult(abiITfCandidateListUIElement_14(ptr, puPage))
    fun GetCurrentPage(puPage: CValuesRef<*>?): Int = memScoped { GetCurrentPage(puPage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea138u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)
    }
}

interface ITfCandidateListUIElementImpl : ITfUIElementImpl {
    fun GetUpdatedFlags(pdwFlags: COpaquePointer?): Int
    fun GetDocumentMgr(ppdim: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int
    fun GetSelection(puIndex: COpaquePointer?): Int
    fun GetString(uIndex: UInt, pstr: COpaquePointer?): Int
    fun GetPageIndex(pIndex: COpaquePointer?, uSize: UInt, puPageCnt: COpaquePointer?): Int
    fun SetPageIndex(pIndex: COpaquePointer?, uPageCnt: UInt): Int
    fun GetCurrentPage(puPage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea138u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea1ea138u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL), guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfCandidateListUIElementImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).IsShown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetUpdatedFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetPageIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfCandidateListUIElementImpl).SetPageIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementImpl).GetCurrentPage(a0) } },
            ))
        }
    }
}

private fun abiITfCandidateListUIElementBehavior_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfCandidateListUIElementBehavior_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfCandidateListUIElementBehavior_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfCandidateListUIElementBehavior(ptr: COpaquePointer) : ITfCandidateListUIElement(ptr) {
    fun SetSelection(nIndex: UInt): Int = checkHresult(abiITfCandidateListUIElementBehavior_15(ptr, nIndex))
    fun Finalize(): Int = checkHresult(abiITfCandidateListUIElementBehavior_16(ptr))
    fun Abort(): Int = checkHresult(abiITfCandidateListUIElementBehavior_17(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85fad185u, 0x58ceu, 0x497au, 0x9460355366b64b9auL)
    }
}

interface ITfCandidateListUIElementBehaviorImpl : ITfCandidateListUIElementImpl {
    fun SetSelection(nIndex: UInt): Int
    fun Finalize(): Int
    fun Abort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85fad185u, 0x58ceu, 0x497au, 0x9460355366b64b9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85fad185u, 0x58ceu, 0x497au, 0x9460355366b64b9auL), guidOf(0xea1ea138u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL), guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).IsShown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetUpdatedFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetPageIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).SetPageIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).GetCurrentPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).SetSelection(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).Finalize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfCandidateListUIElementBehaviorImpl).Abort() } },
            ))
        }
    }
}

private fun abiITfCandidateString_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCandidateString_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfCandidateString(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetString(pbstr: CPointer<*>?): Int = checkHresult(abiITfCandidateString_3(ptr, pbstr))
    fun GetString(pbstr: CValuesRef<*>?): Int = memScoped { GetString(pbstr?.getPointer(this)) }
    fun GetIndex(pnIndex: CPointer<*>?): Int = checkHresult(abiITfCandidateString_4(ptr, pnIndex))
    fun GetIndex(pnIndex: CValuesRef<*>?): Int = memScoped { GetIndex(pnIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x581f317eu, 0xfd9du, 0x443fu, 0xb972ed00467c5d40uL)
    }
}

interface ITfCandidateStringImpl {
    fun GetString(pbstr: COpaquePointer?): Int
    fun GetIndex(pnIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x581f317eu, 0xfd9du, 0x443fu, 0xb972ed00467c5d40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x581f317eu, 0xfd9du, 0x443fu, 0xb972ed00467c5d40uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateStringImpl).GetString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCandidateStringImpl).GetIndex(a0) } },
            ))
        }
    }
}

private fun abiITfCategoryMgr_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfCategoryMgr_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfCategoryMgr_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiITfCategoryMgr_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiITfCategoryMgr_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiITfCategoryMgr_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCategoryMgr_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfCategoryMgr_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITfCategoryMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterCategory(rclsid: CPointer<*>?, rcatid: CPointer<*>?, rguid: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_3(ptr, rclsid, rcatid, rguid))
    fun RegisterCategory(rclsid: CValuesRef<*>?, rcatid: CValuesRef<*>?, rguid: CValuesRef<*>?): Int = memScoped { RegisterCategory(rclsid?.getPointer(this), rcatid?.getPointer(this), rguid?.getPointer(this)) }
    fun UnregisterCategory(rclsid: CPointer<*>?, rcatid: CPointer<*>?, rguid: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_4(ptr, rclsid, rcatid, rguid))
    fun UnregisterCategory(rclsid: CValuesRef<*>?, rcatid: CValuesRef<*>?, rguid: CValuesRef<*>?): Int = memScoped { UnregisterCategory(rclsid?.getPointer(this), rcatid?.getPointer(this), rguid?.getPointer(this)) }
    fun EnumCategoriesInItem(rguid: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_5(ptr, rguid, ppEnum))
    fun EnumCategoriesInItem(rguid: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumCategoriesInItem(rguid?.getPointer(this), ppEnum?.getPointer(this)) }
    fun EnumItemsInCategory(rcatid: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_6(ptr, rcatid, ppEnum))
    fun EnumItemsInCategory(rcatid: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumItemsInCategory(rcatid?.getPointer(this), ppEnum?.getPointer(this)) }
    fun FindClosestCategory(rguid: CPointer<*>?, pcatid: CPointer<*>?, ppcatidList: CPointer<*>?, ulCount: UInt): Int = checkHresult(abiITfCategoryMgr_7(ptr, rguid, pcatid, ppcatidList, ulCount))
    fun FindClosestCategory(rguid: CValuesRef<*>?, pcatid: CValuesRef<*>?, ppcatidList: CValuesRef<*>?, ulCount: UInt): Int = memScoped { FindClosestCategory(rguid?.getPointer(this), pcatid?.getPointer(this), ppcatidList?.getPointer(this), ulCount) }
    fun RegisterGUIDDescription(rclsid: CPointer<*>?, rguid: CPointer<*>?, pchDesc: CPointer<*>?, cch: UInt): Int = checkHresult(abiITfCategoryMgr_8(ptr, rclsid, rguid, pchDesc, cch))
    fun RegisterGUIDDescription(rclsid: CValuesRef<*>?, rguid: CValuesRef<*>?, pchDesc: CValuesRef<*>?, cch: UInt): Int = memScoped { RegisterGUIDDescription(rclsid?.getPointer(this), rguid?.getPointer(this), pchDesc?.getPointer(this), cch) }
    fun UnregisterGUIDDescription(rclsid: CPointer<*>?, rguid: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_9(ptr, rclsid, rguid))
    fun UnregisterGUIDDescription(rclsid: CValuesRef<*>?, rguid: CValuesRef<*>?): Int = memScoped { UnregisterGUIDDescription(rclsid?.getPointer(this), rguid?.getPointer(this)) }
    fun GetGUIDDescription(rguid: CPointer<*>?, pbstrDesc: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_10(ptr, rguid, pbstrDesc))
    fun GetGUIDDescription(rguid: CValuesRef<*>?, pbstrDesc: CValuesRef<*>?): Int = memScoped { GetGUIDDescription(rguid?.getPointer(this), pbstrDesc?.getPointer(this)) }
    fun RegisterGUIDDWORD(rclsid: CPointer<*>?, rguid: CPointer<*>?, dw: UInt): Int = checkHresult(abiITfCategoryMgr_11(ptr, rclsid, rguid, dw))
    fun RegisterGUIDDWORD(rclsid: CValuesRef<*>?, rguid: CValuesRef<*>?, dw: UInt): Int = memScoped { RegisterGUIDDWORD(rclsid?.getPointer(this), rguid?.getPointer(this), dw) }
    fun UnregisterGUIDDWORD(rclsid: CPointer<*>?, rguid: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_12(ptr, rclsid, rguid))
    fun UnregisterGUIDDWORD(rclsid: CValuesRef<*>?, rguid: CValuesRef<*>?): Int = memScoped { UnregisterGUIDDWORD(rclsid?.getPointer(this), rguid?.getPointer(this)) }
    fun GetGUIDDWORD(rguid: CPointer<*>?, pdw: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_13(ptr, rguid, pdw))
    fun GetGUIDDWORD(rguid: CValuesRef<*>?, pdw: CValuesRef<*>?): Int = memScoped { GetGUIDDWORD(rguid?.getPointer(this), pdw?.getPointer(this)) }
    fun RegisterGUID(rguid: CPointer<*>?, pguidatom: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_14(ptr, rguid, pguidatom))
    fun RegisterGUID(rguid: CValuesRef<*>?, pguidatom: CValuesRef<*>?): Int = memScoped { RegisterGUID(rguid?.getPointer(this), pguidatom?.getPointer(this)) }
    fun GetGUID(guidatom: UInt, pguid: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_15(ptr, guidatom, pguid))
    fun GetGUID(guidatom: UInt, pguid: CValuesRef<*>?): Int = memScoped { GetGUID(guidatom, pguid?.getPointer(this)) }
    fun IsEqualTfGuidAtom(guidatom: UInt, rguid: CPointer<*>?, pfEqual: CPointer<*>?): Int = checkHresult(abiITfCategoryMgr_16(ptr, guidatom, rguid, pfEqual))
    fun IsEqualTfGuidAtom(guidatom: UInt, rguid: CValuesRef<*>?, pfEqual: CValuesRef<*>?): Int = memScoped { IsEqualTfGuidAtom(guidatom, rguid?.getPointer(this), pfEqual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3acefb5u, 0xf69du, 0x4905u, 0x938ffcadcf4be830uL)
    }
}

interface ITfCategoryMgrImpl {
    fun RegisterCategory(rclsid: COpaquePointer?, rcatid: COpaquePointer?, rguid: COpaquePointer?): Int
    fun UnregisterCategory(rclsid: COpaquePointer?, rcatid: COpaquePointer?, rguid: COpaquePointer?): Int
    fun EnumCategoriesInItem(rguid: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun EnumItemsInCategory(rcatid: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun FindClosestCategory(rguid: COpaquePointer?, pcatid: COpaquePointer?, ppcatidList: COpaquePointer?, ulCount: UInt): Int
    fun RegisterGUIDDescription(rclsid: COpaquePointer?, rguid: COpaquePointer?, pchDesc: COpaquePointer?, cch: UInt): Int
    fun UnregisterGUIDDescription(rclsid: COpaquePointer?, rguid: COpaquePointer?): Int
    fun GetGUIDDescription(rguid: COpaquePointer?, pbstrDesc: COpaquePointer?): Int
    fun RegisterGUIDDWORD(rclsid: COpaquePointer?, rguid: COpaquePointer?, dw: UInt): Int
    fun UnregisterGUIDDWORD(rclsid: COpaquePointer?, rguid: COpaquePointer?): Int
    fun GetGUIDDWORD(rguid: COpaquePointer?, pdw: COpaquePointer?): Int
    fun RegisterGUID(rguid: COpaquePointer?, pguidatom: COpaquePointer?): Int
    fun GetGUID(guidatom: UInt, pguid: COpaquePointer?): Int
    fun IsEqualTfGuidAtom(guidatom: UInt, rguid: COpaquePointer?, pfEqual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3acefb5u, 0xf69du, 0x4905u, 0x938ffcadcf4be830uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3acefb5u, 0xf69du, 0x4905u, 0x938ffcadcf4be830uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).RegisterCategory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).UnregisterCategory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).EnumCategoriesInItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).EnumItemsInCategory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITfCategoryMgrImpl).FindClosestCategory(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITfCategoryMgrImpl).RegisterGUIDDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).UnregisterGUIDDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).GetGUIDDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITfCategoryMgrImpl).RegisterGUIDDWORD(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).UnregisterGUIDDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).GetGUIDDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).RegisterGUID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).GetGUID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfCategoryMgrImpl).IsEqualTfGuidAtom(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfCleanupContextDurationSink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfCleanupContextDurationSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfCleanupContextDurationSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStartCleanupContext(): Int = checkHresult(abiITfCleanupContextDurationSink_3(ptr))
    fun OnEndCleanupContext(): Int = checkHresult(abiITfCleanupContextDurationSink_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45c35144u, 0x154eu, 0x4797u, 0xbed8d33ae7bf8794uL)
    }
}

interface ITfCleanupContextDurationSinkImpl {
    fun OnStartCleanupContext(): Int
    fun OnEndCleanupContext(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45c35144u, 0x154eu, 0x4797u, 0xbed8d33ae7bf8794uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45c35144u, 0x154eu, 0x4797u, 0xbed8d33ae7bf8794uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfCleanupContextDurationSinkImpl).OnStartCleanupContext() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfCleanupContextDurationSinkImpl).OnEndCleanupContext() } },
            ))
        }
    }
}

private fun abiITfCleanupContextSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfCleanupContextSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCleanupContext(ecWrite: UInt, pic: CPointer<*>?): Int = checkHresult(abiITfCleanupContextSink_3(ptr, ecWrite, pic))
    fun OnCleanupContext(ecWrite: UInt, pic: CValuesRef<*>?): Int = memScoped { OnCleanupContext(ecWrite, pic?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1689689u, 0x7acbu, 0x4e9bu, 0xab7c7ea46b12b522uL)
    }
}

interface ITfCleanupContextSinkImpl {
    fun OnCleanupContext(ecWrite: UInt, pic: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1689689u, 0x7acbu, 0x4e9bu, 0xab7c7ea46b12b522uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1689689u, 0x7acbu, 0x4e9bu, 0xab7c7ea46b12b522uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCleanupContextSinkImpl).OnCleanupContext(a0, a1) } },
            ))
        }
    }
}

private fun abiITfClientId_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfClientId(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClientId(rclsid: CPointer<*>?, ptid: CPointer<*>?): Int = checkHresult(abiITfClientId_3(ptr, rclsid, ptid))
    fun GetClientId(rclsid: CValuesRef<*>?, ptid: CValuesRef<*>?): Int = memScoped { GetClientId(rclsid?.getPointer(this), ptid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd60a7b49u, 0x1b9fu, 0x4be2u, 0xb70247e9dc05dec3uL)
    }
}

interface ITfClientIdImpl {
    fun GetClientId(rclsid: COpaquePointer?, ptid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd60a7b49u, 0x1b9fu, 0x4be2u, 0xb70247e9dc05dec3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd60a7b49u, 0x1b9fu, 0x4be2u, 0xb70247e9dc05dec3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfClientIdImpl).GetClientId(a0, a1) } },
            ))
        }
    }
}

private fun abiITfCompartment_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfCompartment_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfCompartment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetValue(tid: UInt, pvarValue: CPointer<*>?): Int = checkHresult(abiITfCompartment_3(ptr, tid, pvarValue))
    fun SetValue(tid: UInt, pvarValue: CValuesRef<*>?): Int = memScoped { SetValue(tid, pvarValue?.getPointer(this)) }
    fun GetValue(pvarValue: CPointer<*>?): Int = checkHresult(abiITfCompartment_4(ptr, pvarValue))
    fun GetValue(pvarValue: CValuesRef<*>?): Int = memScoped { GetValue(pvarValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb08f7a9u, 0x607au, 0x4384u, 0x8623056892b64371uL)
    }
}

interface ITfCompartmentImpl {
    fun SetValue(tid: UInt, pvarValue: COpaquePointer?): Int
    fun GetValue(pvarValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb08f7a9u, 0x607au, 0x4384u, 0x8623056892b64371uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb08f7a9u, 0x607au, 0x4384u, 0x8623056892b64371uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCompartmentImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCompartmentImpl).GetValue(a0) } },
            ))
        }
    }
}

private fun abiITfCompartmentEventSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfCompartmentEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnChange(rguid: CPointer<*>?): Int = checkHresult(abiITfCompartmentEventSink_3(ptr, rguid))
    fun OnChange(rguid: CValuesRef<*>?): Int = memScoped { OnChange(rguid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x743abd5fu, 0xf26du, 0x48dfu, 0x8cc5238492419b64uL)
    }
}

interface ITfCompartmentEventSinkImpl {
    fun OnChange(rguid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x743abd5fu, 0xf26du, 0x48dfu, 0x8cc5238492419b64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x743abd5fu, 0xf26du, 0x48dfu, 0x8cc5238492419b64uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCompartmentEventSinkImpl).OnChange(a0) } },
            ))
        }
    }
}

private fun abiITfCompartmentMgr_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfCompartmentMgr_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfCompartmentMgr_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfCompartmentMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCompartment(rguid: CPointer<*>?, ppcomp: CPointer<*>?): Int = checkHresult(abiITfCompartmentMgr_3(ptr, rguid, ppcomp))
    fun GetCompartment(rguid: CValuesRef<*>?, ppcomp: CValuesRef<*>?): Int = memScoped { GetCompartment(rguid?.getPointer(this), ppcomp?.getPointer(this)) }
    fun ClearCompartment(tid: UInt, rguid: CPointer<*>?): Int = checkHresult(abiITfCompartmentMgr_4(ptr, tid, rguid))
    fun ClearCompartment(tid: UInt, rguid: CValuesRef<*>?): Int = memScoped { ClearCompartment(tid, rguid?.getPointer(this)) }
    fun EnumCompartments(ppEnum: CPointer<*>?): Int = checkHresult(abiITfCompartmentMgr_5(ptr, ppEnum))
    fun EnumCompartments(ppEnum: CValuesRef<*>?): Int = memScoped { EnumCompartments(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dcf57acu, 0x18adu, 0x438bu, 0x824d979bffb74b7cuL)
    }
}

interface ITfCompartmentMgrImpl {
    fun GetCompartment(rguid: COpaquePointer?, ppcomp: COpaquePointer?): Int
    fun ClearCompartment(tid: UInt, rguid: COpaquePointer?): Int
    fun EnumCompartments(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dcf57acu, 0x18adu, 0x438bu, 0x824d979bffb74b7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7dcf57acu, 0x18adu, 0x438bu, 0x824d979bffb74b7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfCompartmentMgrImpl).GetCompartment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCompartmentMgrImpl).ClearCompartment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCompartmentMgrImpl).EnumCompartments(a0) } },
            ))
        }
    }
}

private fun abiITfComposition_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfComposition_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfComposition_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfComposition_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfComposition(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRange(ppRange: CPointer<*>?): Int = checkHresult(abiITfComposition_3(ptr, ppRange))
    fun GetRange(ppRange: CValuesRef<*>?): Int = memScoped { GetRange(ppRange?.getPointer(this)) }
    fun ShiftStart(ecWrite: UInt, pNewStart: CPointer<*>?): Int = checkHresult(abiITfComposition_4(ptr, ecWrite, pNewStart))
    fun ShiftStart(ecWrite: UInt, pNewStart: CValuesRef<*>?): Int = memScoped { ShiftStart(ecWrite, pNewStart?.getPointer(this)) }
    fun ShiftEnd(ecWrite: UInt, pNewEnd: CPointer<*>?): Int = checkHresult(abiITfComposition_5(ptr, ecWrite, pNewEnd))
    fun ShiftEnd(ecWrite: UInt, pNewEnd: CValuesRef<*>?): Int = memScoped { ShiftEnd(ecWrite, pNewEnd?.getPointer(this)) }
    fun EndComposition(ecWrite: UInt): Int = checkHresult(abiITfComposition_6(ptr, ecWrite))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20168d64u, 0x5a8fu, 0x4a5au, 0xb7bdcfa29f4d0fd9uL)
    }
}

interface ITfCompositionImpl {
    fun GetRange(ppRange: COpaquePointer?): Int
    fun ShiftStart(ecWrite: UInt, pNewStart: COpaquePointer?): Int
    fun ShiftEnd(ecWrite: UInt, pNewEnd: COpaquePointer?): Int
    fun EndComposition(ecWrite: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20168d64u, 0x5a8fu, 0x4a5au, 0xb7bdcfa29f4d0fd9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20168d64u, 0x5a8fu, 0x4a5au, 0xb7bdcfa29f4d0fd9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCompositionImpl).GetRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCompositionImpl).ShiftStart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCompositionImpl).ShiftEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfCompositionImpl).EndComposition(a0) } },
            ))
        }
    }
}

private fun abiITfCompositionSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfCompositionSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCompositionTerminated(ecWrite: UInt, pComposition: CPointer<*>?): Int = checkHresult(abiITfCompositionSink_3(ptr, ecWrite, pComposition))
    fun OnCompositionTerminated(ecWrite: UInt, pComposition: CValuesRef<*>?): Int = memScoped { OnCompositionTerminated(ecWrite, pComposition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa781718cu, 0x579au, 0x4b15u, 0xa28032b8577acc5euL)
    }
}

interface ITfCompositionSinkImpl {
    fun OnCompositionTerminated(ecWrite: UInt, pComposition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa781718cu, 0x579au, 0x4b15u, 0xa28032b8577acc5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa781718cu, 0x579au, 0x4b15u, 0xa28032b8577acc5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfCompositionSinkImpl).OnCompositionTerminated(a0, a1) } },
            ))
        }
    }
}

private fun abiITfCompositionView_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfCompositionView_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfCompositionView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwnerClsid(pclsid: CPointer<*>?): Int = checkHresult(abiITfCompositionView_3(ptr, pclsid))
    fun GetOwnerClsid(pclsid: CValuesRef<*>?): Int = memScoped { GetOwnerClsid(pclsid?.getPointer(this)) }
    fun GetRange(ppRange: CPointer<*>?): Int = checkHresult(abiITfCompositionView_4(ptr, ppRange))
    fun GetRange(ppRange: CValuesRef<*>?): Int = memScoped { GetRange(ppRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7540241u, 0xf9a1u, 0x4364u, 0xbefcdbcd2c4395b7uL)
    }
}

interface ITfCompositionViewImpl {
    fun GetOwnerClsid(pclsid: COpaquePointer?): Int
    fun GetRange(ppRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7540241u, 0xf9a1u, 0x4364u, 0xbefcdbcd2c4395b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7540241u, 0xf9a1u, 0x4364u, 0xbefcdbcd2c4395b7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCompositionViewImpl).GetOwnerClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfCompositionViewImpl).GetRange(a0) } },
            ))
        }
    }
}

private fun abiITfConfigureSystemKeystrokeFeed_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfConfigureSystemKeystrokeFeed_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfConfigureSystemKeystrokeFeed(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DisableSystemKeystrokeFeed(): Int = checkHresult(abiITfConfigureSystemKeystrokeFeed_3(ptr))
    fun EnableSystemKeystrokeFeed(): Int = checkHresult(abiITfConfigureSystemKeystrokeFeed_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2c969au, 0xbc9cu, 0x437cu, 0x84ee951c49b1a764uL)
    }
}

interface ITfConfigureSystemKeystrokeFeedImpl {
    fun DisableSystemKeystrokeFeed(): Int
    fun EnableSystemKeystrokeFeed(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2c969au, 0xbc9cu, 0x437cu, 0x84ee951c49b1a764uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2c969au, 0xbc9cu, 0x437cu, 0x84ee951c49b1a764uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfConfigureSystemKeystrokeFeedImpl).DisableSystemKeystrokeFeed() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfConfigureSystemKeystrokeFeedImpl).EnableSystemKeystrokeFeed() } },
            ))
        }
    }
}

private fun abiITfContext_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiITfContext_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfContext_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiITfContext_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITfContext_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfContext_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContext_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfContext_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfContext_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiITfContext_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContext_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContext_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITfContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestEditSession(tid: UInt, pes: CPointer<*>?, dwFlags: UInt, phrSession: CPointer<*>?): Int = checkHresult(abiITfContext_3(ptr, tid, pes, dwFlags, phrSession))
    fun RequestEditSession(tid: UInt, pes: CValuesRef<*>?, dwFlags: UInt, phrSession: CValuesRef<*>?): Int = memScoped { RequestEditSession(tid, pes?.getPointer(this), dwFlags, phrSession?.getPointer(this)) }
    fun InWriteSession(tid: UInt, pfWriteSession: CPointer<*>?): Int = checkHresult(abiITfContext_4(ptr, tid, pfWriteSession))
    fun InWriteSession(tid: UInt, pfWriteSession: CValuesRef<*>?): Int = memScoped { InWriteSession(tid, pfWriteSession?.getPointer(this)) }
    fun GetSelection(ec: UInt, ulIndex: UInt, ulCount: UInt, pSelection: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITfContext_5(ptr, ec, ulIndex, ulCount, pSelection, pcFetched))
    fun GetSelection(ec: UInt, ulIndex: UInt, ulCount: UInt, pSelection: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { GetSelection(ec, ulIndex, ulCount, pSelection?.getPointer(this), pcFetched?.getPointer(this)) }
    fun SetSelection(ec: UInt, ulCount: UInt, pSelection: CPointer<*>?): Int = checkHresult(abiITfContext_6(ptr, ec, ulCount, pSelection))
    fun SetSelection(ec: UInt, ulCount: UInt, pSelection: CValuesRef<*>?): Int = memScoped { SetSelection(ec, ulCount, pSelection?.getPointer(this)) }
    fun GetStart(ec: UInt, ppStart: CPointer<*>?): Int = checkHresult(abiITfContext_7(ptr, ec, ppStart))
    fun GetStart(ec: UInt, ppStart: CValuesRef<*>?): Int = memScoped { GetStart(ec, ppStart?.getPointer(this)) }
    fun GetEnd(ec: UInt, ppEnd: CPointer<*>?): Int = checkHresult(abiITfContext_8(ptr, ec, ppEnd))
    fun GetEnd(ec: UInt, ppEnd: CValuesRef<*>?): Int = memScoped { GetEnd(ec, ppEnd?.getPointer(this)) }
    fun GetActiveView(ppView: CPointer<*>?): Int = checkHresult(abiITfContext_9(ptr, ppView))
    fun GetActiveView(ppView: CValuesRef<*>?): Int = memScoped { GetActiveView(ppView?.getPointer(this)) }
    fun EnumViews(ppEnum: CPointer<*>?): Int = checkHresult(abiITfContext_10(ptr, ppEnum))
    fun EnumViews(ppEnum: CValuesRef<*>?): Int = memScoped { EnumViews(ppEnum?.getPointer(this)) }
    fun GetStatus(pdcs: CPointer<*>?): Int = checkHresult(abiITfContext_11(ptr, pdcs))
    fun GetStatus(pdcs: CValuesRef<*>?): Int = memScoped { GetStatus(pdcs?.getPointer(this)) }
    fun GetProperty(guidProp: CPointer<*>?, ppProp: CPointer<*>?): Int = checkHresult(abiITfContext_12(ptr, guidProp, ppProp))
    fun GetProperty(guidProp: CValuesRef<*>?, ppProp: CValuesRef<*>?): Int = memScoped { GetProperty(guidProp?.getPointer(this), ppProp?.getPointer(this)) }
    fun GetAppProperty(guidProp: CPointer<*>?, ppProp: CPointer<*>?): Int = checkHresult(abiITfContext_13(ptr, guidProp, ppProp))
    fun GetAppProperty(guidProp: CValuesRef<*>?, ppProp: CValuesRef<*>?): Int = memScoped { GetAppProperty(guidProp?.getPointer(this), ppProp?.getPointer(this)) }
    fun TrackProperties(prgProp: CPointer<*>?, cProp: UInt, prgAppProp: CPointer<*>?, cAppProp: UInt, ppProperty: CPointer<*>?): Int = checkHresult(abiITfContext_14(ptr, prgProp, cProp, prgAppProp, cAppProp, ppProperty))
    fun TrackProperties(prgProp: CValuesRef<*>?, cProp: UInt, prgAppProp: CValuesRef<*>?, cAppProp: UInt, ppProperty: CValuesRef<*>?): Int = memScoped { TrackProperties(prgProp?.getPointer(this), cProp, prgAppProp?.getPointer(this), cAppProp, ppProperty?.getPointer(this)) }
    fun EnumProperties(ppEnum: CPointer<*>?): Int = checkHresult(abiITfContext_15(ptr, ppEnum))
    fun EnumProperties(ppEnum: CValuesRef<*>?): Int = memScoped { EnumProperties(ppEnum?.getPointer(this)) }
    fun GetDocumentMgr(ppDm: CPointer<*>?): Int = checkHresult(abiITfContext_16(ptr, ppDm))
    fun GetDocumentMgr(ppDm: CValuesRef<*>?): Int = memScoped { GetDocumentMgr(ppDm?.getPointer(this)) }
    fun CreateRangeBackup(ec: UInt, pRange: CPointer<*>?, ppBackup: CPointer<*>?): Int = checkHresult(abiITfContext_17(ptr, ec, pRange, ppBackup))
    fun CreateRangeBackup(ec: UInt, pRange: CValuesRef<*>?, ppBackup: CValuesRef<*>?): Int = memScoped { CreateRangeBackup(ec, pRange?.getPointer(this), ppBackup?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7fdu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfContextImpl {
    fun RequestEditSession(tid: UInt, pes: COpaquePointer?, dwFlags: UInt, phrSession: COpaquePointer?): Int
    fun InWriteSession(tid: UInt, pfWriteSession: COpaquePointer?): Int
    fun GetSelection(ec: UInt, ulIndex: UInt, ulCount: UInt, pSelection: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun SetSelection(ec: UInt, ulCount: UInt, pSelection: COpaquePointer?): Int
    fun GetStart(ec: UInt, ppStart: COpaquePointer?): Int
    fun GetEnd(ec: UInt, ppEnd: COpaquePointer?): Int
    fun GetActiveView(ppView: COpaquePointer?): Int
    fun EnumViews(ppEnum: COpaquePointer?): Int
    fun GetStatus(pdcs: COpaquePointer?): Int
    fun GetProperty(guidProp: COpaquePointer?, ppProp: COpaquePointer?): Int
    fun GetAppProperty(guidProp: COpaquePointer?, ppProp: COpaquePointer?): Int
    fun TrackProperties(prgProp: COpaquePointer?, cProp: UInt, prgAppProp: COpaquePointer?, cAppProp: UInt, ppProperty: COpaquePointer?): Int
    fun EnumProperties(ppEnum: COpaquePointer?): Int
    fun GetDocumentMgr(ppDm: COpaquePointer?): Int
    fun CreateRangeBackup(ec: UInt, pRange: COpaquePointer?, ppBackup: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7fdu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e7fdu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).RequestEditSession(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).InWriteSession(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetSelection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).SetSelection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetStart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetActiveView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).EnumViews(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetAppProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).TrackProperties(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).EnumProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).GetDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfContextImpl).CreateRangeBackup(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfContextComposition_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiITfContextComposition_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextComposition_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfContextComposition_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class ITfContextComposition(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartComposition(ecWrite: UInt, pCompositionRange: CPointer<*>?, pSink: CPointer<*>?, ppComposition: CPointer<*>?): Int = checkHresult(abiITfContextComposition_3(ptr, ecWrite, pCompositionRange, pSink, ppComposition))
    fun StartComposition(ecWrite: UInt, pCompositionRange: CValuesRef<*>?, pSink: CValuesRef<*>?, ppComposition: CValuesRef<*>?): Int = memScoped { StartComposition(ecWrite, pCompositionRange?.getPointer(this), pSink?.getPointer(this), ppComposition?.getPointer(this)) }
    fun EnumCompositions(ppEnum: CPointer<*>?): Int = checkHresult(abiITfContextComposition_4(ptr, ppEnum))
    fun EnumCompositions(ppEnum: CValuesRef<*>?): Int = memScoped { EnumCompositions(ppEnum?.getPointer(this)) }
    fun FindComposition(ecRead: UInt, pTestRange: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiITfContextComposition_5(ptr, ecRead, pTestRange, ppEnum))
    fun FindComposition(ecRead: UInt, pTestRange: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { FindComposition(ecRead, pTestRange?.getPointer(this), ppEnum?.getPointer(this)) }
    fun TakeOwnership(ecWrite: UInt, pComposition: CPointer<*>?, pSink: CPointer<*>?, ppComposition: CPointer<*>?): Int = checkHresult(abiITfContextComposition_6(ptr, ecWrite, pComposition, pSink, ppComposition))
    fun TakeOwnership(ecWrite: UInt, pComposition: CValuesRef<*>?, pSink: CValuesRef<*>?, ppComposition: CValuesRef<*>?): Int = memScoped { TakeOwnership(ecWrite, pComposition?.getPointer(this), pSink?.getPointer(this), ppComposition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd40c8aaeu, 0xac92u, 0x4fc7u, 0x9a110ee0e23aa39buL)
    }
}

interface ITfContextCompositionImpl {
    fun StartComposition(ecWrite: UInt, pCompositionRange: COpaquePointer?, pSink: COpaquePointer?, ppComposition: COpaquePointer?): Int
    fun EnumCompositions(ppEnum: COpaquePointer?): Int
    fun FindComposition(ecRead: UInt, pTestRange: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun TakeOwnership(ecWrite: UInt, pComposition: COpaquePointer?, pSink: COpaquePointer?, ppComposition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd40c8aaeu, 0xac92u, 0x4fc7u, 0x9a110ee0e23aa39buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd40c8aaeu, 0xac92u, 0x4fc7u, 0x9a110ee0e23aa39buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextCompositionImpl).StartComposition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextCompositionImpl).EnumCompositions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfContextCompositionImpl).FindComposition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextCompositionImpl).TakeOwnership(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfContextKeyEventSink_3(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfContextKeyEventSink_4(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfContextKeyEventSink_5(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfContextKeyEventSink_6(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

open class ITfContextKeyEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnKeyDown(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfContextKeyEventSink_3(ptr, wParam, lParam, pfEaten))
    fun OnKeyDown(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnKeyDown(wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnKeyUp(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfContextKeyEventSink_4(ptr, wParam, lParam, pfEaten))
    fun OnKeyUp(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnKeyUp(wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnTestKeyDown(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfContextKeyEventSink_5(ptr, wParam, lParam, pfEaten))
    fun OnTestKeyDown(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnTestKeyDown(wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnTestKeyUp(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfContextKeyEventSink_6(ptr, wParam, lParam, pfEaten))
    fun OnTestKeyUp(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnTestKeyUp(wParam, lParam, pfEaten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x552ba5du, 0xc835u, 0x4934u, 0xbf50846aaa67432fuL)
    }
}

interface ITfContextKeyEventSinkImpl {
    fun OnKeyDown(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnKeyUp(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnTestKeyDown(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnTestKeyUp(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x552ba5du, 0xc835u, 0x4934u, 0xbf50846aaa67432fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x552ba5du, 0xc835u, 0x4934u, 0xbf50846aaa67432fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfContextKeyEventSinkImpl).OnKeyDown(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfContextKeyEventSinkImpl).OnKeyUp(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfContextKeyEventSinkImpl).OnTestKeyDown(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfContextKeyEventSinkImpl).OnTestKeyUp(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfContextOwner_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITfContextOwner_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiITfContextOwner_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextOwner_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextOwner_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextOwner_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfContextOwner(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetACPFromPoint(ptScreen: CPointer<*>?, dwFlags: UInt, pacp: CPointer<*>?): Int = checkHresult(abiITfContextOwner_3(ptr, ptScreen, dwFlags, pacp))
    fun GetACPFromPoint(ptScreen: CValuesRef<*>?, dwFlags: UInt, pacp: CValuesRef<*>?): Int = memScoped { GetACPFromPoint(ptScreen?.getPointer(this), dwFlags, pacp?.getPointer(this)) }
    fun GetTextExt(acpStart: Int, acpEnd: Int, prc: CPointer<*>?, pfClipped: CPointer<*>?): Int = checkHresult(abiITfContextOwner_4(ptr, acpStart, acpEnd, prc, pfClipped))
    fun GetTextExt(acpStart: Int, acpEnd: Int, prc: CValuesRef<*>?, pfClipped: CValuesRef<*>?): Int = memScoped { GetTextExt(acpStart, acpEnd, prc?.getPointer(this), pfClipped?.getPointer(this)) }
    fun GetScreenExt(prc: CPointer<*>?): Int = checkHresult(abiITfContextOwner_5(ptr, prc))
    fun GetScreenExt(prc: CValuesRef<*>?): Int = memScoped { GetScreenExt(prc?.getPointer(this)) }
    fun GetStatus(pdcs: CPointer<*>?): Int = checkHresult(abiITfContextOwner_6(ptr, pdcs))
    fun GetStatus(pdcs: CValuesRef<*>?): Int = memScoped { GetStatus(pdcs?.getPointer(this)) }
    fun GetWnd(phwnd: CPointer<*>?): Int = checkHresult(abiITfContextOwner_7(ptr, phwnd))
    fun GetWnd(phwnd: CValuesRef<*>?): Int = memScoped { GetWnd(phwnd?.getPointer(this)) }
    fun GetAttribute(rguidAttribute: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiITfContextOwner_8(ptr, rguidAttribute, pvarValue))
    fun GetAttribute(rguidAttribute: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { GetAttribute(rguidAttribute?.getPointer(this), pvarValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e80cu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfContextOwnerImpl {
    fun GetACPFromPoint(ptScreen: COpaquePointer?, dwFlags: UInt, pacp: COpaquePointer?): Int
    fun GetTextExt(acpStart: Int, acpEnd: Int, prc: COpaquePointer?, pfClipped: COpaquePointer?): Int
    fun GetScreenExt(prc: COpaquePointer?): Int
    fun GetStatus(pdcs: COpaquePointer?): Int
    fun GetWnd(phwnd: COpaquePointer?): Int
    fun GetAttribute(rguidAttribute: COpaquePointer?, pvarValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e80cu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e80cu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerImpl).GetACPFromPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerImpl).GetTextExt(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerImpl).GetScreenExt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerImpl).GetWnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerImpl).GetAttribute(a0, a1) } },
            ))
        }
    }
}

private fun abiITfContextOwnerCompositionServices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfContextOwnerCompositionServices(ptr: COpaquePointer) : ITfContextComposition(ptr) {
    fun TerminateComposition(pComposition: CPointer<*>?): Int = checkHresult(abiITfContextOwnerCompositionServices_7(ptr, pComposition))
    fun TerminateComposition(pComposition: CValuesRef<*>?): Int = memScoped { TerminateComposition(pComposition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86462810u, 0x593bu, 0x4916u, 0x976419c08e9ce110uL)
    }
}

interface ITfContextOwnerCompositionServicesImpl : ITfContextCompositionImpl {
    fun TerminateComposition(pComposition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86462810u, 0x593bu, 0x4916u, 0x976419c08e9ce110uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86462810u, 0x593bu, 0x4916u, 0x976419c08e9ce110uL), guidOf(0xd40c8aaeu, 0xac92u, 0x4fc7u, 0x9a110ee0e23aa39buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionServicesImpl).StartComposition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionServicesImpl).EnumCompositions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionServicesImpl).FindComposition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionServicesImpl).TakeOwnership(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionServicesImpl).TerminateComposition(a0) } },
            ))
        }
    }
}

private fun abiITfContextOwnerCompositionSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfContextOwnerCompositionSink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfContextOwnerCompositionSink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfContextOwnerCompositionSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStartComposition(pComposition: CPointer<*>?, pfOk: CPointer<*>?): Int = checkHresult(abiITfContextOwnerCompositionSink_3(ptr, pComposition, pfOk))
    fun OnStartComposition(pComposition: CValuesRef<*>?, pfOk: CValuesRef<*>?): Int = memScoped { OnStartComposition(pComposition?.getPointer(this), pfOk?.getPointer(this)) }
    fun OnUpdateComposition(pComposition: CPointer<*>?, pRangeNew: CPointer<*>?): Int = checkHresult(abiITfContextOwnerCompositionSink_4(ptr, pComposition, pRangeNew))
    fun OnUpdateComposition(pComposition: CValuesRef<*>?, pRangeNew: CValuesRef<*>?): Int = memScoped { OnUpdateComposition(pComposition?.getPointer(this), pRangeNew?.getPointer(this)) }
    fun OnEndComposition(pComposition: CPointer<*>?): Int = checkHresult(abiITfContextOwnerCompositionSink_5(ptr, pComposition))
    fun OnEndComposition(pComposition: CValuesRef<*>?): Int = memScoped { OnEndComposition(pComposition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f20aa40u, 0xb57au, 0x4f34u, 0x96ab3576f377cc79uL)
    }
}

interface ITfContextOwnerCompositionSinkImpl {
    fun OnStartComposition(pComposition: COpaquePointer?, pfOk: COpaquePointer?): Int
    fun OnUpdateComposition(pComposition: COpaquePointer?, pRangeNew: COpaquePointer?): Int
    fun OnEndComposition(pComposition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f20aa40u, 0xb57au, 0x4f34u, 0x96ab3576f377cc79uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f20aa40u, 0xb57au, 0x4f34u, 0x96ab3576f377cc79uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionSinkImpl).OnStartComposition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionSinkImpl).OnUpdateComposition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerCompositionSinkImpl).OnEndComposition(a0) } },
            ))
        }
    }
}

private fun abiITfContextOwnerServices_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfContextOwnerServices_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfContextOwnerServices_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextOwnerServices_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITfContextOwnerServices_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITfContextOwnerServices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextOwnerServices_9(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class ITfContextOwnerServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLayoutChange(): Int = checkHresult(abiITfContextOwnerServices_3(ptr))
    fun OnStatusChange(dwFlags: UInt): Int = checkHresult(abiITfContextOwnerServices_4(ptr, dwFlags))
    fun OnAttributeChange(rguidAttribute: CPointer<*>?): Int = checkHresult(abiITfContextOwnerServices_5(ptr, rguidAttribute))
    fun OnAttributeChange(rguidAttribute: CValuesRef<*>?): Int = memScoped { OnAttributeChange(rguidAttribute?.getPointer(this)) }
    fun Serialize(pProp: CPointer<*>?, pRange: CPointer<*>?, pHdr: CPointer<*>?, pStream: CPointer<*>?): Int = checkHresult(abiITfContextOwnerServices_6(ptr, pProp, pRange, pHdr, pStream))
    fun Serialize(pProp: CValuesRef<*>?, pRange: CValuesRef<*>?, pHdr: CValuesRef<*>?, pStream: CValuesRef<*>?): Int = memScoped { Serialize(pProp?.getPointer(this), pRange?.getPointer(this), pHdr?.getPointer(this), pStream?.getPointer(this)) }
    fun Unserialize(pProp: CPointer<*>?, pHdr: CPointer<*>?, pStream: CPointer<*>?, pLoader: CPointer<*>?): Int = checkHresult(abiITfContextOwnerServices_7(ptr, pProp, pHdr, pStream, pLoader))
    fun Unserialize(pProp: CValuesRef<*>?, pHdr: CValuesRef<*>?, pStream: CValuesRef<*>?, pLoader: CValuesRef<*>?): Int = memScoped { Unserialize(pProp?.getPointer(this), pHdr?.getPointer(this), pStream?.getPointer(this), pLoader?.getPointer(this)) }
    fun ForceLoadProperty(pProp: CPointer<*>?): Int = checkHresult(abiITfContextOwnerServices_8(ptr, pProp))
    fun ForceLoadProperty(pProp: CValuesRef<*>?): Int = memScoped { ForceLoadProperty(pProp?.getPointer(this)) }
    fun CreateRange(acpStart: Int, acpEnd: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITfContextOwnerServices_9(ptr, acpStart, acpEnd, ppRange))
    fun CreateRange(acpStart: Int, acpEnd: Int, ppRange: CValuesRef<*>?): Int = memScoped { CreateRange(acpStart, acpEnd, ppRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb23eb630u, 0x3e1cu, 0x11d3u, 0xa7450050040ab407uL)
    }
}

interface ITfContextOwnerServicesImpl {
    fun OnLayoutChange(): Int
    fun OnStatusChange(dwFlags: UInt): Int
    fun OnAttributeChange(rguidAttribute: COpaquePointer?): Int
    fun Serialize(pProp: COpaquePointer?, pRange: COpaquePointer?, pHdr: COpaquePointer?, pStream: COpaquePointer?): Int
    fun Unserialize(pProp: COpaquePointer?, pHdr: COpaquePointer?, pStream: COpaquePointer?, pLoader: COpaquePointer?): Int
    fun ForceLoadProperty(pProp: COpaquePointer?): Int
    fun CreateRange(acpStart: Int, acpEnd: Int, ppRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb23eb630u, 0x3e1cu, 0x11d3u, 0xa7450050040ab407uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb23eb630u, 0x3e1cu, 0x11d3u, 0xa7450050040ab407uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerServicesImpl).OnLayoutChange() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfContextOwnerServicesImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerServicesImpl).OnAttributeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerServicesImpl).Serialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerServicesImpl).Unserialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerServicesImpl).ForceLoadProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITfContextOwnerServicesImpl).CreateRange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfContextView_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiITfContextView_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiITfContextView_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfContextView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfContextView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRangeFromPoint(ec: UInt, ppt: CPointer<*>?, dwFlags: UInt, ppRange: CPointer<*>?): Int = checkHresult(abiITfContextView_3(ptr, ec, ppt, dwFlags, ppRange))
    fun GetRangeFromPoint(ec: UInt, ppt: CValuesRef<*>?, dwFlags: UInt, ppRange: CValuesRef<*>?): Int = memScoped { GetRangeFromPoint(ec, ppt?.getPointer(this), dwFlags, ppRange?.getPointer(this)) }
    fun GetTextExt(ec: UInt, pRange: CPointer<*>?, prc: CPointer<*>?, pfClipped: CPointer<*>?): Int = checkHresult(abiITfContextView_4(ptr, ec, pRange, prc, pfClipped))
    fun GetTextExt(ec: UInt, pRange: CValuesRef<*>?, prc: CValuesRef<*>?, pfClipped: CValuesRef<*>?): Int = memScoped { GetTextExt(ec, pRange?.getPointer(this), prc?.getPointer(this), pfClipped?.getPointer(this)) }
    fun GetScreenExt(prc: CPointer<*>?): Int = checkHresult(abiITfContextView_5(ptr, prc))
    fun GetScreenExt(prc: CValuesRef<*>?): Int = memScoped { GetScreenExt(prc?.getPointer(this)) }
    fun GetWnd(phwnd: CPointer<*>?): Int = checkHresult(abiITfContextView_6(ptr, phwnd))
    fun GetWnd(phwnd: CValuesRef<*>?): Int = memScoped { GetWnd(phwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2433bf8eu, 0xf9bu, 0x435cu, 0xba2c180611978c30uL)
    }
}

interface ITfContextViewImpl {
    fun GetRangeFromPoint(ec: UInt, ppt: COpaquePointer?, dwFlags: UInt, ppRange: COpaquePointer?): Int
    fun GetTextExt(ec: UInt, pRange: COpaquePointer?, prc: COpaquePointer?, pfClipped: COpaquePointer?): Int
    fun GetScreenExt(prc: COpaquePointer?): Int
    fun GetWnd(phwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2433bf8eu, 0xf9bu, 0x435cu, 0xba2c180611978c30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2433bf8eu, 0xf9bu, 0x435cu, 0xba2c180611978c30uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITfContextViewImpl).GetRangeFromPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfContextViewImpl).GetTextExt(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextViewImpl).GetScreenExt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfContextViewImpl).GetWnd(a0) } },
            ))
        }
    }
}

private fun abiITfCreatePropertyStore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITfCreatePropertyStore_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

open class ITfCreatePropertyStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsStoreSerializable(guidProp: CPointer<*>?, pRange: CPointer<*>?, pPropStore: CPointer<*>?, pfSerializable: CPointer<*>?): Int = checkHresult(abiITfCreatePropertyStore_3(ptr, guidProp, pRange, pPropStore, pfSerializable))
    fun IsStoreSerializable(guidProp: CValuesRef<*>?, pRange: CValuesRef<*>?, pPropStore: CValuesRef<*>?, pfSerializable: CValuesRef<*>?): Int = memScoped { IsStoreSerializable(guidProp?.getPointer(this), pRange?.getPointer(this), pPropStore?.getPointer(this), pfSerializable?.getPointer(this)) }
    fun CreatePropertyStore(guidProp: CPointer<*>?, pRange: CPointer<*>?, cb: UInt, pStream: CPointer<*>?, ppStore: CPointer<*>?): Int = checkHresult(abiITfCreatePropertyStore_4(ptr, guidProp, pRange, cb, pStream, ppStore))
    fun CreatePropertyStore(guidProp: CValuesRef<*>?, pRange: CValuesRef<*>?, cb: UInt, pStream: CValuesRef<*>?, ppStore: CValuesRef<*>?): Int = memScoped { CreatePropertyStore(guidProp?.getPointer(this), pRange?.getPointer(this), cb, pStream?.getPointer(this), ppStore?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2463fbf0u, 0xb0afu, 0x11d2u, 0xafc500105a2799b5uL)
    }
}

interface ITfCreatePropertyStoreImpl {
    fun IsStoreSerializable(guidProp: COpaquePointer?, pRange: COpaquePointer?, pPropStore: COpaquePointer?, pfSerializable: COpaquePointer?): Int
    fun CreatePropertyStore(guidProp: COpaquePointer?, pRange: COpaquePointer?, cb: UInt, pStream: COpaquePointer?, ppStore: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2463fbf0u, 0xb0afu, 0x11d2u, 0xafc500105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2463fbf0u, 0xb0afu, 0x11d2u, 0xafc500105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfCreatePropertyStoreImpl).IsStoreSerializable(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfCreatePropertyStoreImpl).CreatePropertyStore(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiITfDisplayAttributeInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDisplayAttributeInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDisplayAttributeInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDisplayAttributeInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDisplayAttributeInfo_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfDisplayAttributeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGUID(pguid: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeInfo_3(ptr, pguid))
    fun GetGUID(pguid: CValuesRef<*>?): Int = memScoped { GetGUID(pguid?.getPointer(this)) }
    fun GetDescription(pbstrDesc: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeInfo_4(ptr, pbstrDesc))
    fun GetDescription(pbstrDesc: CValuesRef<*>?): Int = memScoped { GetDescription(pbstrDesc?.getPointer(this)) }
    fun GetAttributeInfo(pda: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeInfo_5(ptr, pda))
    fun GetAttributeInfo(pda: CValuesRef<*>?): Int = memScoped { GetAttributeInfo(pda?.getPointer(this)) }
    fun SetAttributeInfo(pda: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeInfo_6(ptr, pda))
    fun SetAttributeInfo(pda: CValuesRef<*>?): Int = memScoped { SetAttributeInfo(pda?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiITfDisplayAttributeInfo_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70528852u, 0x2f26u, 0x4aeau, 0x8c96215150578932uL)
    }
}

interface ITfDisplayAttributeInfoImpl {
    fun GetGUID(pguid: COpaquePointer?): Int
    fun GetDescription(pbstrDesc: COpaquePointer?): Int
    fun GetAttributeInfo(pda: COpaquePointer?): Int
    fun SetAttributeInfo(pda: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70528852u, 0x2f26u, 0x4aeau, 0x8c96215150578932uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70528852u, 0x2f26u, 0x4aeau, 0x8c96215150578932uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeInfoImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeInfoImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeInfoImpl).GetAttributeInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeInfoImpl).SetAttributeInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeInfoImpl).Reset() } },
            ))
        }
    }
}

private fun abiITfDisplayAttributeMgr_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfDisplayAttributeMgr_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDisplayAttributeMgr_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITfDisplayAttributeMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUpdateInfo(): Int = checkHresult(abiITfDisplayAttributeMgr_3(ptr))
    fun EnumDisplayAttributeInfo(ppEnum: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeMgr_4(ptr, ppEnum))
    fun EnumDisplayAttributeInfo(ppEnum: CValuesRef<*>?): Int = memScoped { EnumDisplayAttributeInfo(ppEnum?.getPointer(this)) }
    fun GetDisplayAttributeInfo(guid: CPointer<*>?, ppInfo: CPointer<*>?, pclsidOwner: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeMgr_5(ptr, guid, ppInfo, pclsidOwner))
    fun GetDisplayAttributeInfo(guid: CValuesRef<*>?, ppInfo: CValuesRef<*>?, pclsidOwner: CValuesRef<*>?): Int = memScoped { GetDisplayAttributeInfo(guid?.getPointer(this), ppInfo?.getPointer(this), pclsidOwner?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ded7393u, 0x5db1u, 0x475cu, 0x9e71a39111b0ff67uL)
    }
}

interface ITfDisplayAttributeMgrImpl {
    fun OnUpdateInfo(): Int
    fun EnumDisplayAttributeInfo(ppEnum: COpaquePointer?): Int
    fun GetDisplayAttributeInfo(guid: COpaquePointer?, ppInfo: COpaquePointer?, pclsidOwner: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ded7393u, 0x5db1u, 0x475cu, 0x9e71a39111b0ff67uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ded7393u, 0x5db1u, 0x475cu, 0x9e71a39111b0ff67uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeMgrImpl).OnUpdateInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeMgrImpl).EnumDisplayAttributeInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeMgrImpl).GetDisplayAttributeInfo(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfDisplayAttributeNotifySink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfDisplayAttributeNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUpdateInfo(): Int = checkHresult(abiITfDisplayAttributeNotifySink_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad56f402u, 0xe162u, 0x4f25u, 0x908f7d577cf9bda9uL)
    }
}

interface ITfDisplayAttributeNotifySinkImpl {
    fun OnUpdateInfo(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad56f402u, 0xe162u, 0x4f25u, 0x908f7d577cf9bda9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad56f402u, 0xe162u, 0x4f25u, 0x908f7d577cf9bda9uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeNotifySinkImpl).OnUpdateInfo() } },
            ))
        }
    }
}

private fun abiITfDisplayAttributeProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDisplayAttributeProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfDisplayAttributeProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumDisplayAttributeInfo(ppEnum: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeProvider_3(ptr, ppEnum))
    fun EnumDisplayAttributeInfo(ppEnum: CValuesRef<*>?): Int = memScoped { EnumDisplayAttributeInfo(ppEnum?.getPointer(this)) }
    fun GetDisplayAttributeInfo(guid: CPointer<*>?, ppInfo: CPointer<*>?): Int = checkHresult(abiITfDisplayAttributeProvider_4(ptr, guid, ppInfo))
    fun GetDisplayAttributeInfo(guid: CValuesRef<*>?, ppInfo: CValuesRef<*>?): Int = memScoped { GetDisplayAttributeInfo(guid?.getPointer(this), ppInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfee47777u, 0x163cu, 0x4769u, 0x996a6e9c50ad8f54uL)
    }
}

interface ITfDisplayAttributeProviderImpl {
    fun EnumDisplayAttributeInfo(ppEnum: COpaquePointer?): Int
    fun GetDisplayAttributeInfo(guid: COpaquePointer?, ppInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfee47777u, 0x163cu, 0x4769u, 0x996a6e9c50ad8f54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfee47777u, 0x163cu, 0x4769u, 0x996a6e9c50ad8f54uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeProviderImpl).EnumDisplayAttributeInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfDisplayAttributeProviderImpl).GetDisplayAttributeInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiITfDocumentMgr_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiITfDocumentMgr_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDocumentMgr_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfDocumentMgr_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDocumentMgr_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfDocumentMgr_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfDocumentMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateContext(tidOwner: UInt, dwFlags: UInt, punk: CPointer<*>?, ppic: CPointer<*>?, pecTextStore: CPointer<*>?): Int = checkHresult(abiITfDocumentMgr_3(ptr, tidOwner, dwFlags, punk, ppic, pecTextStore))
    fun CreateContext(tidOwner: UInt, dwFlags: UInt, punk: CValuesRef<*>?, ppic: CValuesRef<*>?, pecTextStore: CValuesRef<*>?): Int = memScoped { CreateContext(tidOwner, dwFlags, punk?.getPointer(this), ppic?.getPointer(this), pecTextStore?.getPointer(this)) }
    fun Push(pic: CPointer<*>?): Int = checkHresult(abiITfDocumentMgr_4(ptr, pic))
    fun Push(pic: CValuesRef<*>?): Int = memScoped { Push(pic?.getPointer(this)) }
    fun Pop(dwFlags: UInt): Int = checkHresult(abiITfDocumentMgr_5(ptr, dwFlags))
    fun GetTop(ppic: CPointer<*>?): Int = checkHresult(abiITfDocumentMgr_6(ptr, ppic))
    fun GetTop(ppic: CValuesRef<*>?): Int = memScoped { GetTop(ppic?.getPointer(this)) }
    fun GetBase(ppic: CPointer<*>?): Int = checkHresult(abiITfDocumentMgr_7(ptr, ppic))
    fun GetBase(ppic: CValuesRef<*>?): Int = memScoped { GetBase(ppic?.getPointer(this)) }
    fun EnumContexts(ppEnum: CPointer<*>?): Int = checkHresult(abiITfDocumentMgr_8(ptr, ppEnum))
    fun EnumContexts(ppEnum: CValuesRef<*>?): Int = memScoped { EnumContexts(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f4u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfDocumentMgrImpl {
    fun CreateContext(tidOwner: UInt, dwFlags: UInt, punk: COpaquePointer?, ppic: COpaquePointer?, pecTextStore: COpaquePointer?): Int
    fun Push(pic: COpaquePointer?): Int
    fun Pop(dwFlags: UInt): Int
    fun GetTop(ppic: COpaquePointer?): Int
    fun GetBase(ppic: COpaquePointer?): Int
    fun EnumContexts(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f4u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e7f4u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfDocumentMgrImpl).CreateContext(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDocumentMgrImpl).Push(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfDocumentMgrImpl).Pop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDocumentMgrImpl).GetTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDocumentMgrImpl).GetBase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfDocumentMgrImpl).EnumContexts(a0) } },
            ))
        }
    }
}

private fun abiITfEditRecord_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfEditRecord_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

open class ITfEditRecord(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSelectionStatus(pfChanged: CPointer<*>?): Int = checkHresult(abiITfEditRecord_3(ptr, pfChanged))
    fun GetSelectionStatus(pfChanged: CValuesRef<*>?): Int = memScoped { GetSelectionStatus(pfChanged?.getPointer(this)) }
    fun GetTextAndPropertyUpdates(dwFlags: UInt, prgProperties: CPointer<*>?, cProperties: UInt, ppEnum: CPointer<*>?): Int = checkHresult(abiITfEditRecord_4(ptr, dwFlags, prgProperties, cProperties, ppEnum))
    fun GetTextAndPropertyUpdates(dwFlags: UInt, prgProperties: CValuesRef<*>?, cProperties: UInt, ppEnum: CValuesRef<*>?): Int = memScoped { GetTextAndPropertyUpdates(dwFlags, prgProperties?.getPointer(this), cProperties, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42d4d099u, 0x7c1au, 0x4a89u, 0xb8366c6f22160df0uL)
    }
}

interface ITfEditRecordImpl {
    fun GetSelectionStatus(pfChanged: COpaquePointer?): Int
    fun GetTextAndPropertyUpdates(dwFlags: UInt, prgProperties: COpaquePointer?, cProperties: UInt, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42d4d099u, 0x7c1au, 0x4a89u, 0xb8366c6f22160df0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42d4d099u, 0x7c1au, 0x4a89u, 0xb8366c6f22160df0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfEditRecordImpl).GetSelectionStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITfEditRecordImpl).GetTextAndPropertyUpdates(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfEditSession_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfEditSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoEditSession(ec: UInt): Int = checkHresult(abiITfEditSession_3(ptr, ec))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e803u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfEditSessionImpl {
    fun DoEditSession(ec: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e803u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e803u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfEditSessionImpl).DoEditSession(a0) } },
            ))
        }
    }
}

private fun abiITfEditTransactionSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfEditTransactionSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfEditTransactionSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStartEditTransaction(pic: CPointer<*>?): Int = checkHresult(abiITfEditTransactionSink_3(ptr, pic))
    fun OnStartEditTransaction(pic: CValuesRef<*>?): Int = memScoped { OnStartEditTransaction(pic?.getPointer(this)) }
    fun OnEndEditTransaction(pic: CPointer<*>?): Int = checkHresult(abiITfEditTransactionSink_4(ptr, pic))
    fun OnEndEditTransaction(pic: CValuesRef<*>?): Int = memScoped { OnEndEditTransaction(pic?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x708fbf70u, 0xb520u, 0x416bu, 0xb06c2c41ab44f8bauL)
    }
}

interface ITfEditTransactionSinkImpl {
    fun OnStartEditTransaction(pic: COpaquePointer?): Int
    fun OnEndEditTransaction(pic: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x708fbf70u, 0xb520u, 0x416bu, 0xb06c2c41ab44f8bauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x708fbf70u, 0xb520u, 0x416bu, 0xb06c2c41ab44f8bauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfEditTransactionSinkImpl).OnStartEditTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfEditTransactionSinkImpl).OnEndEditTransaction(a0) } },
            ))
        }
    }
}

private fun abiITfFnAdviseText_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiITfFnAdviseText_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfFnAdviseText(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun OnTextUpdate(pRange: CPointer<*>?, pchText: CPointer<*>?, cch: Int): Int = checkHresult(abiITfFnAdviseText_4(ptr, pRange, pchText, cch))
    fun OnTextUpdate(pRange: CValuesRef<*>?, pchText: CValuesRef<*>?, cch: Int): Int = memScoped { OnTextUpdate(pRange?.getPointer(this), pchText?.getPointer(this), cch) }
    fun OnLatticeUpdate(pRange: CPointer<*>?, pLattice: CPointer<*>?): Int = checkHresult(abiITfFnAdviseText_5(ptr, pRange, pLattice))
    fun OnLatticeUpdate(pRange: CValuesRef<*>?, pLattice: CValuesRef<*>?): Int = memScoped { OnLatticeUpdate(pRange?.getPointer(this), pLattice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3527268bu, 0x7d53u, 0x4dd9u, 0x92b77296ae461249uL)
    }
}

interface ITfFnAdviseTextImpl : ITfFunctionImpl {
    fun OnTextUpdate(pRange: COpaquePointer?, pchText: COpaquePointer?, cch: Int): Int
    fun OnLatticeUpdate(pRange: COpaquePointer?, pLattice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3527268bu, 0x7d53u, 0x4dd9u, 0x92b77296ae461249uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3527268bu, 0x7d53u, 0x4dd9u, 0x92b77296ae461249uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnAdviseTextImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfFnAdviseTextImpl).OnTextUpdate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnAdviseTextImpl).OnLatticeUpdate(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnBalloon_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

open class ITfFnBalloon(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UpdateBalloon(style: Int, pch: CPointer<*>?, cch: UInt): Int = checkHresult(abiITfFnBalloon_3(ptr, style, pch, cch))
    fun UpdateBalloon(style: Int, pch: CValuesRef<*>?, cch: UInt): Int = memScoped { UpdateBalloon(style, pch?.getPointer(this), cch) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bab89e4u, 0x5fbeu, 0x45f4u, 0xa5bcdca36ad225a8uL)
    }
}

interface ITfFnBalloonImpl {
    fun UpdateBalloon(style: Int, pch: COpaquePointer?, cch: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bab89e4u, 0x5fbeu, 0x45f4u, 0xa5bcdca36ad225a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bab89e4u, 0x5fbeu, 0x45f4u, 0xa5bcdca36ad225a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITfFnBalloonImpl).UpdateBalloon(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfFnConfigure_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ITfFnConfigure(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun Show(hwndParent: CPointer<*>?, langid: UShort, rguidProfile: CPointer<*>?): Int = checkHresult(abiITfFnConfigure_4(ptr, hwndParent, langid, rguidProfile))
    fun Show(hwndParent: CValuesRef<*>?, langid: UShort, rguidProfile: CValuesRef<*>?): Int = memScoped { Show(hwndParent?.getPointer(this), langid, rguidProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88f567c6u, 0x1757u, 0x49f8u, 0xa1b289234c1eeff9uL)
    }
}

interface ITfFnConfigureImpl : ITfFunctionImpl {
    fun Show(hwndParent: COpaquePointer?, langid: UShort, rguidProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88f567c6u, 0x1757u, 0x49f8u, 0xa1b289234c1eeff9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88f567c6u, 0x1757u, 0x49f8u, 0xa1b289234c1eeff9uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnConfigureImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as ITfFnConfigureImpl).Show(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfFnConfigureRegisterEudc_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ITfFnConfigureRegisterEudc(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun Show(hwndParent: CPointer<*>?, langid: UShort, rguidProfile: CPointer<*>?, bstrRegistered: CPointer<*>?): Int = checkHresult(abiITfFnConfigureRegisterEudc_4(ptr, hwndParent, langid, rguidProfile, bstrRegistered))
    fun Show(hwndParent: CValuesRef<*>?, langid: UShort, rguidProfile: CValuesRef<*>?, bstrRegistered: CValuesRef<*>?): Int = memScoped { Show(hwndParent?.getPointer(this), langid, rguidProfile?.getPointer(this), bstrRegistered?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5e26ff5u, 0xd7adu, 0x4304u, 0x913f21a2ed95a1b0uL)
    }
}

interface ITfFnConfigureRegisterEudcImpl : ITfFunctionImpl {
    fun Show(hwndParent: COpaquePointer?, langid: UShort, rguidProfile: COpaquePointer?, bstrRegistered: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5e26ff5u, 0xd7adu, 0x4304u, 0x913f21a2ed95a1b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5e26ff5u, 0xd7adu, 0x4304u, 0x913f21a2ed95a1b0uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnConfigureRegisterEudcImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfFnConfigureRegisterEudcImpl).Show(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfFnConfigureRegisterWord_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ITfFnConfigureRegisterWord(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun Show(hwndParent: CPointer<*>?, langid: UShort, rguidProfile: CPointer<*>?, bstrRegistered: CPointer<*>?): Int = checkHresult(abiITfFnConfigureRegisterWord_4(ptr, hwndParent, langid, rguidProfile, bstrRegistered))
    fun Show(hwndParent: CValuesRef<*>?, langid: UShort, rguidProfile: CValuesRef<*>?, bstrRegistered: CValuesRef<*>?): Int = memScoped { Show(hwndParent?.getPointer(this), langid, rguidProfile?.getPointer(this), bstrRegistered?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb95808au, 0x6d8fu, 0x4bcau, 0x84005390b586aedfuL)
    }
}

interface ITfFnConfigureRegisterWordImpl : ITfFunctionImpl {
    fun Show(hwndParent: COpaquePointer?, langid: UShort, rguidProfile: COpaquePointer?, bstrRegistered: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb95808au, 0x6d8fu, 0x4bcau, 0x84005390b586aedfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb95808au, 0x6d8fu, 0x4bcau, 0x84005390b586aedfuL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnConfigureRegisterWordImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfFnConfigureRegisterWordImpl).Show(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfFnCustomSpeechCommand_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfFnCustomSpeechCommand(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun SetSpeechCommandProvider(pspcmdProvider: CPointer<*>?): Int = checkHresult(abiITfFnCustomSpeechCommand_4(ptr, pspcmdProvider))
    fun SetSpeechCommandProvider(pspcmdProvider: CValuesRef<*>?): Int = memScoped { SetSpeechCommandProvider(pspcmdProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfca6c349u, 0xa12fu, 0x43a3u, 0x8dd65a5a4282577buL)
    }
}

interface ITfFnCustomSpeechCommandImpl : ITfFunctionImpl {
    fun SetSpeechCommandProvider(pspcmdProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfca6c349u, 0xa12fu, 0x43a3u, 0x8dd65a5a4282577buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfca6c349u, 0xa12fu, 0x43a3u, 0x8dd65a5a4282577buL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnCustomSpeechCommandImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnCustomSpeechCommandImpl).SetSpeechCommandProvider(a0) } },
            ))
        }
    }
}

private fun abiITfFnGetLinguisticAlternates_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfFnGetLinguisticAlternates(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun GetAlternates(pRange: CPointer<*>?, ppCandidateList: CPointer<*>?): Int = checkHresult(abiITfFnGetLinguisticAlternates_4(ptr, pRange, ppCandidateList))
    fun GetAlternates(pRange: CValuesRef<*>?, ppCandidateList: CValuesRef<*>?): Int = memScoped { GetAlternates(pRange?.getPointer(this), ppCandidateList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea163ce2u, 0x7a65u, 0x4506u, 0x82a3c528215da64euL)
    }
}

interface ITfFnGetLinguisticAlternatesImpl : ITfFunctionImpl {
    fun GetAlternates(pRange: COpaquePointer?, ppCandidateList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea163ce2u, 0x7a65u, 0x4506u, 0x82a3c528215da64euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea163ce2u, 0x7a65u, 0x4506u, 0x82a3c528215da64euL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnGetLinguisticAlternatesImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnGetLinguisticAlternatesImpl).GetAlternates(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnGetPreferredTouchKeyboardLayout_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfFnGetPreferredTouchKeyboardLayout(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun GetLayout(pTKBLayoutType: CPointer<*>?, pwPreferredLayoutId: CPointer<*>?): Int = checkHresult(abiITfFnGetPreferredTouchKeyboardLayout_4(ptr, pTKBLayoutType, pwPreferredLayoutId))
    fun GetLayout(pTKBLayoutType: CValuesRef<*>?, pwPreferredLayoutId: CValuesRef<*>?): Int = memScoped { GetLayout(pTKBLayoutType?.getPointer(this), pwPreferredLayoutId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f309a41u, 0x590au, 0x4accu, 0xa97fd8efff13fdfcuL)
    }
}

interface ITfFnGetPreferredTouchKeyboardLayoutImpl : ITfFunctionImpl {
    fun GetLayout(pTKBLayoutType: COpaquePointer?, pwPreferredLayoutId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f309a41u, 0x590au, 0x4accu, 0xa97fd8efff13fdfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f309a41u, 0x590au, 0x4accu, 0xa97fd8efff13fdfcuL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnGetPreferredTouchKeyboardLayoutImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnGetPreferredTouchKeyboardLayoutImpl).GetLayout(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnGetSAPIObject_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITfFnGetSAPIObject(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun Get(sObj: Int, ppunk: CPointer<*>?): Int = checkHresult(abiITfFnGetSAPIObject_4(ptr, sObj, ppunk))
    fun Get(sObj: Int, ppunk: CValuesRef<*>?): Int = memScoped { Get(sObj, ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c0ab7eau, 0x167du, 0x4f59u, 0xbfb54693755e90cauL)
    }
}

interface ITfFnGetSAPIObjectImpl : ITfFunctionImpl {
    fun Get(sObj: Int, ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c0ab7eau, 0x167du, 0x4f59u, 0xbfb54693755e90cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c0ab7eau, 0x167du, 0x4f59u, 0xbfb54693755e90cauL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnGetSAPIObjectImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITfFnGetSAPIObjectImpl).Get(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnLMInternal_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfFnLMInternal(ptr: COpaquePointer) : ITfFnLMProcessor(ptr) {
    fun ProcessLattice(pRange: CPointer<*>?): Int = checkHresult(abiITfFnLMInternal_11(ptr, pRange))
    fun ProcessLattice(pRange: CValuesRef<*>?): Int = memScoped { ProcessLattice(pRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b825b1u, 0xac9au, 0x4f7bu, 0xb5adc7168f1ee445uL)
    }
}

interface ITfFnLMInternalImpl : ITfFnLMProcessorImpl {
    fun ProcessLattice(pRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b825b1u, 0xac9au, 0x4f7bu, 0xb5adc7168f1ee445uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b825b1u, 0xac9au, 0x4f7bu, 0xb5adc7168f1ee445uL), guidOf(0x7afbf8e7u, 0xac4bu, 0x4082u, 0xb058890899d3a010uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).QueryRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).QueryLangID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).GetReconversion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).Reconvert(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).QueryKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: Long -> implemented(self) { (it as ITfFnLMInternalImpl).InvokeKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).InvokeFunc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnLMInternalImpl).ProcessLattice(a0) } },
            ))
        }
    }
}

private fun abiITfFnLMProcessor_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfFnLMProcessor_5(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfFnLMProcessor_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfFnLMProcessor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfFnLMProcessor_8(self: COpaquePointer?, a0: Int, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), a2, address(a3))

private fun abiITfFnLMProcessor_9(self: COpaquePointer?, a0: Int, a1: ULong, a2: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), a2)

private fun abiITfFnLMProcessor_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfFnLMProcessor(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun QueryRange(pRange: CPointer<*>?, ppNewRange: CPointer<*>?, pfAccepted: CPointer<*>?): Int = checkHresult(abiITfFnLMProcessor_4(ptr, pRange, ppNewRange, pfAccepted))
    fun QueryRange(pRange: CValuesRef<*>?, ppNewRange: CValuesRef<*>?, pfAccepted: CValuesRef<*>?): Int = memScoped { QueryRange(pRange?.getPointer(this), ppNewRange?.getPointer(this), pfAccepted?.getPointer(this)) }
    fun QueryLangID(langid: UShort, pfAccepted: CPointer<*>?): Int = checkHresult(abiITfFnLMProcessor_5(ptr, langid, pfAccepted))
    fun QueryLangID(langid: UShort, pfAccepted: CValuesRef<*>?): Int = memScoped { QueryLangID(langid, pfAccepted?.getPointer(this)) }
    fun GetReconversion(pRange: CPointer<*>?, ppCandList: CPointer<*>?): Int = checkHresult(abiITfFnLMProcessor_6(ptr, pRange, ppCandList))
    fun GetReconversion(pRange: CValuesRef<*>?, ppCandList: CValuesRef<*>?): Int = memScoped { GetReconversion(pRange?.getPointer(this), ppCandList?.getPointer(this)) }
    fun Reconvert(pRange: CPointer<*>?): Int = checkHresult(abiITfFnLMProcessor_7(ptr, pRange))
    fun Reconvert(pRange: CValuesRef<*>?): Int = memScoped { Reconvert(pRange?.getPointer(this)) }
    fun QueryKey(fUp: Int, vKey: ULong, lparamKeydata: Long, pfInterested: CPointer<*>?): Int = checkHresult(abiITfFnLMProcessor_8(ptr, fUp, vKey, lparamKeydata, pfInterested))
    fun QueryKey(fUp: Int, vKey: ULong, lparamKeydata: Long, pfInterested: CValuesRef<*>?): Int = memScoped { QueryKey(fUp, vKey, lparamKeydata, pfInterested?.getPointer(this)) }
    fun InvokeKey(fUp: Int, vKey: ULong, lparamKeyData: Long): Int = checkHresult(abiITfFnLMProcessor_9(ptr, fUp, vKey, lparamKeyData))
    fun InvokeFunc(pic: CPointer<*>?, refguidFunc: CPointer<*>?): Int = checkHresult(abiITfFnLMProcessor_10(ptr, pic, refguidFunc))
    fun InvokeFunc(pic: CValuesRef<*>?, refguidFunc: CValuesRef<*>?): Int = memScoped { InvokeFunc(pic?.getPointer(this), refguidFunc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7afbf8e7u, 0xac4bu, 0x4082u, 0xb058890899d3a010uL)
    }
}

interface ITfFnLMProcessorImpl : ITfFunctionImpl {
    fun QueryRange(pRange: COpaquePointer?, ppNewRange: COpaquePointer?, pfAccepted: COpaquePointer?): Int
    fun QueryLangID(langid: UShort, pfAccepted: COpaquePointer?): Int
    fun GetReconversion(pRange: COpaquePointer?, ppCandList: COpaquePointer?): Int
    fun Reconvert(pRange: COpaquePointer?): Int
    fun QueryKey(fUp: Int, vKey: ULong, lparamKeydata: Long, pfInterested: COpaquePointer?): Int
    fun InvokeKey(fUp: Int, vKey: ULong, lparamKeyData: Long): Int
    fun InvokeFunc(pic: COpaquePointer?, refguidFunc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7afbf8e7u, 0xac4bu, 0x4082u, 0xb058890899d3a010uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7afbf8e7u, 0xac4bu, 0x4082u, 0xb058890899d3a010uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).QueryRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).QueryLangID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).GetReconversion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).Reconvert(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).QueryKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: Long -> implemented(self) { (it as ITfFnLMProcessorImpl).InvokeKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLMProcessorImpl).InvokeFunc(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnLangProfileUtil_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfFnLangProfileUtil_5(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfFnLangProfileUtil(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun RegisterActiveProfiles(): Int = checkHresult(abiITfFnLangProfileUtil_4(ptr))
    fun IsProfileAvailableForLang(langid: UShort, pfAvailable: CPointer<*>?): Int = checkHresult(abiITfFnLangProfileUtil_5(ptr, langid, pfAvailable))
    fun IsProfileAvailableForLang(langid: UShort, pfAvailable: CValuesRef<*>?): Int = memScoped { IsProfileAvailableForLang(langid, pfAvailable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa87a8574u, 0xa6c1u, 0x4e15u, 0x99f03d3965f548ebuL)
    }
}

interface ITfFnLangProfileUtilImpl : ITfFunctionImpl {
    fun RegisterActiveProfiles(): Int
    fun IsProfileAvailableForLang(langid: UShort, pfAvailable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa87a8574u, 0xa6c1u, 0x4e15u, 0x99f03d3965f548ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa87a8574u, 0xa6c1u, 0x4e15u, 0x99f03d3965f548ebuL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnLangProfileUtilImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfFnLangProfileUtilImpl).RegisterActiveProfiles() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfFnLangProfileUtilImpl).IsProfileAvailableForLang(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnPlayBack_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfFnPlayBack_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfFnPlayBack(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun QueryRange(pRange: CPointer<*>?, ppNewRange: CPointer<*>?, pfPlayable: CPointer<*>?): Int = checkHresult(abiITfFnPlayBack_4(ptr, pRange, ppNewRange, pfPlayable))
    fun QueryRange(pRange: CValuesRef<*>?, ppNewRange: CValuesRef<*>?, pfPlayable: CValuesRef<*>?): Int = memScoped { QueryRange(pRange?.getPointer(this), ppNewRange?.getPointer(this), pfPlayable?.getPointer(this)) }
    fun Play(pRange: CPointer<*>?): Int = checkHresult(abiITfFnPlayBack_5(ptr, pRange))
    fun Play(pRange: CValuesRef<*>?): Int = memScoped { Play(pRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3a416a4u, 0xf64u, 0x11d3u, 0xb5b700c04fc324a1uL)
    }
}

interface ITfFnPlayBackImpl : ITfFunctionImpl {
    fun QueryRange(pRange: COpaquePointer?, ppNewRange: COpaquePointer?, pfPlayable: COpaquePointer?): Int
    fun Play(pRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3a416a4u, 0xf64u, 0x11d3u, 0xb5b700c04fc324a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3a416a4u, 0xf64u, 0x11d3u, 0xb5b700c04fc324a1uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnPlayBackImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFnPlayBackImpl).QueryRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnPlayBackImpl).Play(a0) } },
            ))
        }
    }
}

private fun abiITfFnPropertyUIStatus_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfFnPropertyUIStatus_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ITfFnPropertyUIStatus(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun GetStatus(refguidProp: CPointer<*>?, pdw: CPointer<*>?): Int = checkHresult(abiITfFnPropertyUIStatus_4(ptr, refguidProp, pdw))
    fun GetStatus(refguidProp: CValuesRef<*>?, pdw: CValuesRef<*>?): Int = memScoped { GetStatus(refguidProp?.getPointer(this), pdw?.getPointer(this)) }
    fun SetStatus(refguidProp: CPointer<*>?, dw: UInt): Int = checkHresult(abiITfFnPropertyUIStatus_5(ptr, refguidProp, dw))
    fun SetStatus(refguidProp: CValuesRef<*>?, dw: UInt): Int = memScoped { SetStatus(refguidProp?.getPointer(this), dw) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2338ac6eu, 0x2b9du, 0x44c0u, 0xa75eee64f256b3bduL)
    }
}

interface ITfFnPropertyUIStatusImpl : ITfFunctionImpl {
    fun GetStatus(refguidProp: COpaquePointer?, pdw: COpaquePointer?): Int
    fun SetStatus(refguidProp: COpaquePointer?, dw: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2338ac6eu, 0x2b9du, 0x44c0u, 0xa75eee64f256b3bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2338ac6eu, 0x2b9du, 0x44c0u, 0xa75eee64f256b3bduL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnPropertyUIStatusImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnPropertyUIStatusImpl).GetStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfFnPropertyUIStatusImpl).SetStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiITfFnReconversion_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfFnReconversion_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfFnReconversion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfFnReconversion(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun QueryRange(pRange: CPointer<*>?, ppNewRange: CPointer<*>?, pfConvertable: CPointer<*>?): Int = checkHresult(abiITfFnReconversion_4(ptr, pRange, ppNewRange, pfConvertable))
    fun QueryRange(pRange: CValuesRef<*>?, ppNewRange: CValuesRef<*>?, pfConvertable: CValuesRef<*>?): Int = memScoped { QueryRange(pRange?.getPointer(this), ppNewRange?.getPointer(this), pfConvertable?.getPointer(this)) }
    fun GetReconversion(pRange: CPointer<*>?, ppCandList: CPointer<*>?): Int = checkHresult(abiITfFnReconversion_5(ptr, pRange, ppCandList))
    fun GetReconversion(pRange: CValuesRef<*>?, ppCandList: CValuesRef<*>?): Int = memScoped { GetReconversion(pRange?.getPointer(this), ppCandList?.getPointer(this)) }
    fun Reconvert(pRange: CPointer<*>?): Int = checkHresult(abiITfFnReconversion_6(ptr, pRange))
    fun Reconvert(pRange: CValuesRef<*>?): Int = memScoped { Reconvert(pRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cea93c0u, 0xa58u, 0x11d3u, 0x8df000105a2799b5uL)
    }
}

interface ITfFnReconversionImpl : ITfFunctionImpl {
    fun QueryRange(pRange: COpaquePointer?, ppNewRange: COpaquePointer?, pfConvertable: COpaquePointer?): Int
    fun GetReconversion(pRange: COpaquePointer?, ppCandList: COpaquePointer?): Int
    fun Reconvert(pRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cea93c0u, 0xa58u, 0x11d3u, 0x8df000105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4cea93c0u, 0xa58u, 0x11d3u, 0x8df000105a2799b5uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnReconversionImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFnReconversionImpl).QueryRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfFnReconversionImpl).GetReconversion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnReconversionImpl).Reconvert(a0) } },
            ))
        }
    }
}

private fun abiITfFnSearchCandidateProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfFnSearchCandidateProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITfFnSearchCandidateProvider(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun GetSearchCandidates(bstrQuery: CPointer<*>?, bstrApplicationId: CPointer<*>?, pplist: CPointer<*>?): Int = checkHresult(abiITfFnSearchCandidateProvider_4(ptr, bstrQuery, bstrApplicationId, pplist))
    fun GetSearchCandidates(bstrQuery: CValuesRef<*>?, bstrApplicationId: CValuesRef<*>?, pplist: CValuesRef<*>?): Int = memScoped { GetSearchCandidates(bstrQuery?.getPointer(this), bstrApplicationId?.getPointer(this), pplist?.getPointer(this)) }
    fun SetResult(bstrQuery: CPointer<*>?, bstrApplicationID: CPointer<*>?, bstrResult: CPointer<*>?): Int = checkHresult(abiITfFnSearchCandidateProvider_5(ptr, bstrQuery, bstrApplicationID, bstrResult))
    fun SetResult(bstrQuery: CValuesRef<*>?, bstrApplicationID: CValuesRef<*>?, bstrResult: CValuesRef<*>?): Int = memScoped { SetResult(bstrQuery?.getPointer(this), bstrApplicationID?.getPointer(this), bstrResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a2ad8fu, 0xf27bu, 0x4920u, 0x850167602280175duL)
    }
}

interface ITfFnSearchCandidateProviderImpl : ITfFunctionImpl {
    fun GetSearchCandidates(bstrQuery: COpaquePointer?, bstrApplicationId: COpaquePointer?, pplist: COpaquePointer?): Int
    fun SetResult(bstrQuery: COpaquePointer?, bstrApplicationID: COpaquePointer?, bstrResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a2ad8fu, 0xf27bu, 0x4920u, 0x850167602280175duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87a2ad8fu, 0xf27bu, 0x4920u, 0x850167602280175duL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnSearchCandidateProviderImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFnSearchCandidateProviderImpl).GetSearchCandidates(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFnSearchCandidateProviderImpl).SetResult(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfFnShowHelp_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfFnShowHelp(ptr: COpaquePointer) : ITfFunction(ptr) {
    fun Show(hwndParent: CPointer<*>?): Int = checkHresult(abiITfFnShowHelp_4(ptr, hwndParent))
    fun Show(hwndParent: CValuesRef<*>?): Int = memScoped { Show(hwndParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ab1d30cu, 0x94du, 0x4c29u, 0x8ea50bf59be87bf3uL)
    }
}

interface ITfFnShowHelpImpl : ITfFunctionImpl {
    fun Show(hwndParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ab1d30cu, 0x94du, 0x4c29u, 0x8ea50bf59be87bf3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ab1d30cu, 0x94du, 0x4c29u, 0x8ea50bf59be87bf3uL), guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnShowHelpImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFnShowHelpImpl).Show(a0) } },
            ))
        }
    }
}

private fun abiITfFunction_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfFunction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDisplayName(pbstrName: CPointer<*>?): Int = checkHresult(abiITfFunction_3(ptr, pbstrName))
    fun GetDisplayName(pbstrName: CValuesRef<*>?): Int = memScoped { GetDisplayName(pbstrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)
    }
}

interface ITfFunctionImpl {
    fun GetDisplayName(pbstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb593490u, 0x98fu, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFunctionImpl).GetDisplayName(a0) } },
            ))
        }
    }
}

private fun abiITfFunctionProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfFunctionProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfFunctionProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITfFunctionProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(pguid: CPointer<*>?): Int = checkHresult(abiITfFunctionProvider_3(ptr, pguid))
    fun GetType(pguid: CValuesRef<*>?): Int = memScoped { GetType(pguid?.getPointer(this)) }
    fun GetDescription(pbstrDesc: CPointer<*>?): Int = checkHresult(abiITfFunctionProvider_4(ptr, pbstrDesc))
    fun GetDescription(pbstrDesc: CValuesRef<*>?): Int = memScoped { GetDescription(pbstrDesc?.getPointer(this)) }
    fun GetFunction(rguid: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiITfFunctionProvider_5(ptr, rguid, riid, ppunk))
    fun GetFunction(rguid: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetFunction(rguid?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x101d6610u, 0x990u, 0x11d3u, 0x8df000105a2799b5uL)
    }
}

interface ITfFunctionProviderImpl {
    fun GetType(pguid: COpaquePointer?): Int
    fun GetDescription(pbstrDesc: COpaquePointer?): Int
    fun GetFunction(rguid: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x101d6610u, 0x990u, 0x11d3u, 0x8df000105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x101d6610u, 0x990u, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFunctionProviderImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfFunctionProviderImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfFunctionProviderImpl).GetFunction(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfInputProcessorProfileActivationSink_3(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt())

open class ITfInputProcessorProfileActivationSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnActivated(dwProfileType: UInt, langid: UShort, clsid: CPointer<*>?, catid: CPointer<*>?, guidProfile: CPointer<*>?, hkl: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfInputProcessorProfileActivationSink_3(ptr, dwProfileType, langid, clsid, catid, guidProfile, hkl, dwFlags))
    fun OnActivated(dwProfileType: UInt, langid: UShort, clsid: CValuesRef<*>?, catid: CValuesRef<*>?, guidProfile: CValuesRef<*>?, hkl: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { OnActivated(dwProfileType, langid, clsid?.getPointer(this), catid?.getPointer(this), guidProfile?.getPointer(this), hkl?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c6e74eu, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)
    }
}

interface ITfInputProcessorProfileActivationSinkImpl {
    fun OnActivated(dwProfileType: UInt, langid: UShort, clsid: COpaquePointer?, catid: COpaquePointer?, guidProfile: COpaquePointer?, hkl: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c6e74eu, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71c6e74eu, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as ITfInputProcessorProfileActivationSinkImpl).OnActivated(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiITfInputProcessorProfileMgr_3(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt())

private fun abiITfInputProcessorProfileMgr_4(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt())

private fun abiITfInputProcessorProfileMgr_5(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiITfInputProcessorProfileMgr_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfInputProcessorProfileMgr_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITfInputProcessorProfileMgr_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: Int, a11: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5), a6.toInt(), a7.toInt(), address(a8), a9.toInt(), a10, a11.toInt())

private fun abiITfInputProcessorProfileMgr_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiITfInputProcessorProfileMgr_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfInputProcessorProfileMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ActivateProfile(dwProfileType: UInt, langid: UShort, clsid: CPointer<*>?, guidProfile: CPointer<*>?, hkl: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfInputProcessorProfileMgr_3(ptr, dwProfileType, langid, clsid, guidProfile, hkl, dwFlags))
    fun ActivateProfile(dwProfileType: UInt, langid: UShort, clsid: CValuesRef<*>?, guidProfile: CValuesRef<*>?, hkl: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ActivateProfile(dwProfileType, langid, clsid?.getPointer(this), guidProfile?.getPointer(this), hkl?.getPointer(this), dwFlags) }
    fun DeactivateProfile(dwProfileType: UInt, langid: UShort, clsid: CPointer<*>?, guidProfile: CPointer<*>?, hkl: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfInputProcessorProfileMgr_4(ptr, dwProfileType, langid, clsid, guidProfile, hkl, dwFlags))
    fun DeactivateProfile(dwProfileType: UInt, langid: UShort, clsid: CValuesRef<*>?, guidProfile: CValuesRef<*>?, hkl: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DeactivateProfile(dwProfileType, langid, clsid?.getPointer(this), guidProfile?.getPointer(this), hkl?.getPointer(this), dwFlags) }
    fun GetProfile(dwProfileType: UInt, langid: UShort, clsid: CPointer<*>?, guidProfile: CPointer<*>?, hkl: CPointer<*>?, pProfile: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfileMgr_5(ptr, dwProfileType, langid, clsid, guidProfile, hkl, pProfile))
    fun GetProfile(dwProfileType: UInt, langid: UShort, clsid: CValuesRef<*>?, guidProfile: CValuesRef<*>?, hkl: CValuesRef<*>?, pProfile: CValuesRef<*>?): Int = memScoped { GetProfile(dwProfileType, langid, clsid?.getPointer(this), guidProfile?.getPointer(this), hkl?.getPointer(this), pProfile?.getPointer(this)) }
    fun EnumProfiles(langid: UShort, ppEnum: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfileMgr_6(ptr, langid, ppEnum))
    fun EnumProfiles(langid: UShort, ppEnum: CValuesRef<*>?): Int = memScoped { EnumProfiles(langid, ppEnum?.getPointer(this)) }
    fun ReleaseInputProcessor(rclsid: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfInputProcessorProfileMgr_7(ptr, rclsid, dwFlags))
    fun ReleaseInputProcessor(rclsid: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ReleaseInputProcessor(rclsid?.getPointer(this), dwFlags) }
    fun RegisterProfile(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, pchDesc: CPointer<*>?, cchDesc: UInt, pchIconFile: CPointer<*>?, cchFile: UInt, uIconIndex: UInt, hklsubstitute: CPointer<*>?, dwPreferredLayout: UInt, bEnabledByDefault: Int, dwFlags: UInt): Int = checkHresult(abiITfInputProcessorProfileMgr_8(ptr, rclsid, langid, guidProfile, pchDesc, cchDesc, pchIconFile, cchFile, uIconIndex, hklsubstitute, dwPreferredLayout, bEnabledByDefault, dwFlags))
    fun RegisterProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, pchDesc: CValuesRef<*>?, cchDesc: UInt, pchIconFile: CValuesRef<*>?, cchFile: UInt, uIconIndex: UInt, hklsubstitute: CValuesRef<*>?, dwPreferredLayout: UInt, bEnabledByDefault: Int, dwFlags: UInt): Int = memScoped { RegisterProfile(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), pchDesc?.getPointer(this), cchDesc, pchIconFile?.getPointer(this), cchFile, uIconIndex, hklsubstitute?.getPointer(this), dwPreferredLayout, bEnabledByDefault, dwFlags) }
    fun UnregisterProfile(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfInputProcessorProfileMgr_9(ptr, rclsid, langid, guidProfile, dwFlags))
    fun UnregisterProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { UnregisterProfile(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), dwFlags) }
    fun GetActiveProfile(catid: CPointer<*>?, pProfile: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfileMgr_10(ptr, catid, pProfile))
    fun GetActiveProfile(catid: CValuesRef<*>?, pProfile: CValuesRef<*>?): Int = memScoped { GetActiveProfile(catid?.getPointer(this), pProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c6e74cu, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)
    }
}

interface ITfInputProcessorProfileMgrImpl {
    fun ActivateProfile(dwProfileType: UInt, langid: UShort, clsid: COpaquePointer?, guidProfile: COpaquePointer?, hkl: COpaquePointer?, dwFlags: UInt): Int
    fun DeactivateProfile(dwProfileType: UInt, langid: UShort, clsid: COpaquePointer?, guidProfile: COpaquePointer?, hkl: COpaquePointer?, dwFlags: UInt): Int
    fun GetProfile(dwProfileType: UInt, langid: UShort, clsid: COpaquePointer?, guidProfile: COpaquePointer?, hkl: COpaquePointer?, pProfile: COpaquePointer?): Int
    fun EnumProfiles(langid: UShort, ppEnum: COpaquePointer?): Int
    fun ReleaseInputProcessor(rclsid: COpaquePointer?, dwFlags: UInt): Int
    fun RegisterProfile(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, pchDesc: COpaquePointer?, cchDesc: UInt, pchIconFile: COpaquePointer?, cchFile: UInt, uIconIndex: UInt, hklsubstitute: COpaquePointer?, dwPreferredLayout: UInt, bEnabledByDefault: Int, dwFlags: UInt): Int
    fun UnregisterProfile(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, dwFlags: UInt): Int
    fun GetActiveProfile(catid: COpaquePointer?, pProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c6e74cu, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71c6e74cu, 0xf28u, 0x11d8u, 0xa82a00065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).ActivateProfile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).DeactivateProfile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).GetProfile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).EnumProfiles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).ReleaseInputProcessor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: Int, a11: UInt -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).RegisterProfile(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).UnregisterProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfileMgrImpl).GetActiveProfile(a0, a1) } },
            ))
        }
    }
}

private fun abiITfInputProcessorProfileSubstituteLayout_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ITfInputProcessorProfileSubstituteLayout(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSubstituteKeyboardLayout(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, phKL: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfileSubstituteLayout_3(ptr, rclsid, langid, guidProfile, phKL))
    fun GetSubstituteKeyboardLayout(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { GetSubstituteKeyboardLayout(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), phKL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fd67194u, 0x1002u, 0x4513u, 0xbff2c0ddf6258552uL)
    }
}

interface ITfInputProcessorProfileSubstituteLayoutImpl {
    fun GetSubstituteKeyboardLayout(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, phKL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fd67194u, 0x1002u, 0x4513u, 0xbff2c0ddf6258552uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4fd67194u, 0x1002u, 0x4513u, 0xbff2c0ddf6258552uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfileSubstituteLayoutImpl).GetSubstituteKeyboardLayout(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfInputProcessorProfiles_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfInputProcessorProfiles_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfInputProcessorProfiles_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5), a6.toInt(), a7.toInt())

private fun abiITfInputProcessorProfiles_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITfInputProcessorProfiles_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfInputProcessorProfiles_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiITfInputProcessorProfiles_9(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfInputProcessorProfiles_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITfInputProcessorProfiles_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfInputProcessorProfiles_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiITfInputProcessorProfiles_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfInputProcessorProfiles_14(self: COpaquePointer?, a0: UShort): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfInputProcessorProfiles_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfInputProcessorProfiles_16(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfInputProcessorProfiles_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiITfInputProcessorProfiles_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiITfInputProcessorProfiles_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiITfInputProcessorProfiles_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ITfInputProcessorProfiles(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Register(rclsid: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_3(ptr, rclsid))
    fun Register(rclsid: CValuesRef<*>?): Int = memScoped { Register(rclsid?.getPointer(this)) }
    fun Unregister(rclsid: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_4(ptr, rclsid))
    fun Unregister(rclsid: CValuesRef<*>?): Int = memScoped { Unregister(rclsid?.getPointer(this)) }
    fun AddLanguageProfile(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, pchDesc: CPointer<*>?, cchDesc: UInt, pchIconFile: CPointer<*>?, cchFile: UInt, uIconIndex: UInt): Int = checkHresult(abiITfInputProcessorProfiles_5(ptr, rclsid, langid, guidProfile, pchDesc, cchDesc, pchIconFile, cchFile, uIconIndex))
    fun AddLanguageProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, pchDesc: CValuesRef<*>?, cchDesc: UInt, pchIconFile: CValuesRef<*>?, cchFile: UInt, uIconIndex: UInt): Int = memScoped { AddLanguageProfile(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), pchDesc?.getPointer(this), cchDesc, pchIconFile?.getPointer(this), cchFile, uIconIndex) }
    fun RemoveLanguageProfile(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_6(ptr, rclsid, langid, guidProfile))
    fun RemoveLanguageProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?): Int = memScoped { RemoveLanguageProfile(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this)) }
    fun EnumInputProcessorInfo(ppEnum: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_7(ptr, ppEnum))
    fun EnumInputProcessorInfo(ppEnum: CValuesRef<*>?): Int = memScoped { EnumInputProcessorInfo(ppEnum?.getPointer(this)) }
    fun GetDefaultLanguageProfile(langid: UShort, catid: CPointer<*>?, pclsid: CPointer<*>?, pguidProfile: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_8(ptr, langid, catid, pclsid, pguidProfile))
    fun GetDefaultLanguageProfile(langid: UShort, catid: CValuesRef<*>?, pclsid: CValuesRef<*>?, pguidProfile: CValuesRef<*>?): Int = memScoped { GetDefaultLanguageProfile(langid, catid?.getPointer(this), pclsid?.getPointer(this), pguidProfile?.getPointer(this)) }
    fun SetDefaultLanguageProfile(langid: UShort, rclsid: CPointer<*>?, guidProfiles: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_9(ptr, langid, rclsid, guidProfiles))
    fun SetDefaultLanguageProfile(langid: UShort, rclsid: CValuesRef<*>?, guidProfiles: CValuesRef<*>?): Int = memScoped { SetDefaultLanguageProfile(langid, rclsid?.getPointer(this), guidProfiles?.getPointer(this)) }
    fun ActivateLanguageProfile(rclsid: CPointer<*>?, langid: UShort, guidProfiles: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_10(ptr, rclsid, langid, guidProfiles))
    fun ActivateLanguageProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfiles: CValuesRef<*>?): Int = memScoped { ActivateLanguageProfile(rclsid?.getPointer(this), langid, guidProfiles?.getPointer(this)) }
    fun GetActiveLanguageProfile(rclsid: CPointer<*>?, plangid: CPointer<*>?, pguidProfile: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_11(ptr, rclsid, plangid, pguidProfile))
    fun GetActiveLanguageProfile(rclsid: CValuesRef<*>?, plangid: CValuesRef<*>?, pguidProfile: CValuesRef<*>?): Int = memScoped { GetActiveLanguageProfile(rclsid?.getPointer(this), plangid?.getPointer(this), pguidProfile?.getPointer(this)) }
    fun GetLanguageProfileDescription(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, pbstrProfile: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_12(ptr, rclsid, langid, guidProfile, pbstrProfile))
    fun GetLanguageProfileDescription(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, pbstrProfile: CValuesRef<*>?): Int = memScoped { GetLanguageProfileDescription(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), pbstrProfile?.getPointer(this)) }
    fun GetCurrentLanguage(plangid: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_13(ptr, plangid))
    fun GetCurrentLanguage(plangid: CValuesRef<*>?): Int = memScoped { GetCurrentLanguage(plangid?.getPointer(this)) }
    fun ChangeCurrentLanguage(langid: UShort): Int = checkHresult(abiITfInputProcessorProfiles_14(ptr, langid))
    fun GetLanguageList(ppLangId: CPointer<*>?, pulCount: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_15(ptr, ppLangId, pulCount))
    fun GetLanguageList(ppLangId: CValuesRef<*>?, pulCount: CValuesRef<*>?): Int = memScoped { GetLanguageList(ppLangId?.getPointer(this), pulCount?.getPointer(this)) }
    fun EnumLanguageProfiles(langid: UShort, ppEnum: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_16(ptr, langid, ppEnum))
    fun EnumLanguageProfiles(langid: UShort, ppEnum: CValuesRef<*>?): Int = memScoped { EnumLanguageProfiles(langid, ppEnum?.getPointer(this)) }
    fun EnableLanguageProfile(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, fEnable: Int): Int = checkHresult(abiITfInputProcessorProfiles_17(ptr, rclsid, langid, guidProfile, fEnable))
    fun EnableLanguageProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, fEnable: Int): Int = memScoped { EnableLanguageProfile(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), fEnable) }
    fun IsEnabledLanguageProfile(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, pfEnable: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_18(ptr, rclsid, langid, guidProfile, pfEnable))
    fun IsEnabledLanguageProfile(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, pfEnable: CValuesRef<*>?): Int = memScoped { IsEnabledLanguageProfile(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), pfEnable?.getPointer(this)) }
    fun EnableLanguageProfileByDefault(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, fEnable: Int): Int = checkHresult(abiITfInputProcessorProfiles_19(ptr, rclsid, langid, guidProfile, fEnable))
    fun EnableLanguageProfileByDefault(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, fEnable: Int): Int = memScoped { EnableLanguageProfileByDefault(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), fEnable) }
    fun SubstituteKeyboardLayout(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, hKL: CPointer<*>?): Int = checkHresult(abiITfInputProcessorProfiles_20(ptr, rclsid, langid, guidProfile, hKL))
    fun SubstituteKeyboardLayout(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, hKL: CValuesRef<*>?): Int = memScoped { SubstituteKeyboardLayout(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), hKL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f02b6c5u, 0x7842u, 0x4ee6u, 0x8a0b9a24183a95cauL)
    }
}

interface ITfInputProcessorProfilesImpl {
    fun Register(rclsid: COpaquePointer?): Int
    fun Unregister(rclsid: COpaquePointer?): Int
    fun AddLanguageProfile(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, pchDesc: COpaquePointer?, cchDesc: UInt, pchIconFile: COpaquePointer?, cchFile: UInt, uIconIndex: UInt): Int
    fun RemoveLanguageProfile(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?): Int
    fun EnumInputProcessorInfo(ppEnum: COpaquePointer?): Int
    fun GetDefaultLanguageProfile(langid: UShort, catid: COpaquePointer?, pclsid: COpaquePointer?, pguidProfile: COpaquePointer?): Int
    fun SetDefaultLanguageProfile(langid: UShort, rclsid: COpaquePointer?, guidProfiles: COpaquePointer?): Int
    fun ActivateLanguageProfile(rclsid: COpaquePointer?, langid: UShort, guidProfiles: COpaquePointer?): Int
    fun GetActiveLanguageProfile(rclsid: COpaquePointer?, plangid: COpaquePointer?, pguidProfile: COpaquePointer?): Int
    fun GetLanguageProfileDescription(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, pbstrProfile: COpaquePointer?): Int
    fun GetCurrentLanguage(plangid: COpaquePointer?): Int
    fun ChangeCurrentLanguage(langid: UShort): Int
    fun GetLanguageList(ppLangId: COpaquePointer?, pulCount: COpaquePointer?): Int
    fun EnumLanguageProfiles(langid: UShort, ppEnum: COpaquePointer?): Int
    fun EnableLanguageProfile(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, fEnable: Int): Int
    fun IsEnabledLanguageProfile(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, pfEnable: COpaquePointer?): Int
    fun EnableLanguageProfileByDefault(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, fEnable: Int): Int
    fun SubstituteKeyboardLayout(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, hKL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f02b6c5u, 0x7842u, 0x4ee6u, 0x8a0b9a24183a95cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f02b6c5u, 0x7842u, 0x4ee6u, 0x8a0b9a24183a95cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).Register(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).Unregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: UInt -> implemented(self) { (it as ITfInputProcessorProfilesImpl).AddLanguageProfile(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).RemoveLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).EnumInputProcessorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).GetDefaultLanguageProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).SetDefaultLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).ActivateLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).GetActiveLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).GetLanguageProfileDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).GetCurrentLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ITfInputProcessorProfilesImpl).ChangeCurrentLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).GetLanguageList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).EnumLanguageProfiles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfInputProcessorProfilesImpl).EnableLanguageProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).IsEnabledLanguageProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfInputProcessorProfilesImpl).EnableLanguageProfileByDefault(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesImpl).SubstituteKeyboardLayout(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfInputProcessorProfilesEx_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), a5.toInt())

open class ITfInputProcessorProfilesEx(ptr: COpaquePointer) : ITfInputProcessorProfiles(ptr) {
    fun SetLanguageProfileDisplayName(rclsid: CPointer<*>?, langid: UShort, guidProfile: CPointer<*>?, pchFile: CPointer<*>?, cchFile: UInt, uResId: UInt): Int = checkHresult(abiITfInputProcessorProfilesEx_21(ptr, rclsid, langid, guidProfile, pchFile, cchFile, uResId))
    fun SetLanguageProfileDisplayName(rclsid: CValuesRef<*>?, langid: UShort, guidProfile: CValuesRef<*>?, pchFile: CValuesRef<*>?, cchFile: UInt, uResId: UInt): Int = memScoped { SetLanguageProfileDisplayName(rclsid?.getPointer(this), langid, guidProfile?.getPointer(this), pchFile?.getPointer(this), cchFile, uResId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x892f230fu, 0xfe00u, 0x4a41u, 0xa98efcd6de0d35efuL)
    }
}

interface ITfInputProcessorProfilesExImpl : ITfInputProcessorProfilesImpl {
    fun SetLanguageProfileDisplayName(rclsid: COpaquePointer?, langid: UShort, guidProfile: COpaquePointer?, pchFile: COpaquePointer?, cchFile: UInt, uResId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x892f230fu, 0xfe00u, 0x4a41u, 0xa98efcd6de0d35efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x892f230fu, 0xfe00u, 0x4a41u, 0xa98efcd6de0d35efuL), guidOf(0x1f02b6c5u, 0x7842u, 0x4ee6u, 0x8a0b9a24183a95cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).Register(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).Unregister(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: UInt -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).AddLanguageProfile(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).RemoveLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).EnumInputProcessorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).GetDefaultLanguageProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).SetDefaultLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).ActivateLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).GetActiveLanguageProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).GetLanguageProfileDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).GetCurrentLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).ChangeCurrentLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).GetLanguageList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).EnumLanguageProfiles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).EnableLanguageProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).IsEnabledLanguageProfile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).EnableLanguageProfileByDefault(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).SubstituteKeyboardLayout(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt -> implemented(self) { (it as ITfInputProcessorProfilesExImpl).SetLanguageProfileDisplayName(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiITfInputScope_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfInputScope_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfInputScope_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfInputScope_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfInputScope_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfInputScope(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputScopes(pprgInputScopes: CPointer<*>?, pcCount: CPointer<*>?): Int = checkHresult(abiITfInputScope_3(ptr, pprgInputScopes, pcCount))
    fun GetInputScopes(pprgInputScopes: CValuesRef<*>?, pcCount: CValuesRef<*>?): Int = memScoped { GetInputScopes(pprgInputScopes?.getPointer(this), pcCount?.getPointer(this)) }
    fun GetPhrase(ppbstrPhrases: CPointer<*>?, pcCount: CPointer<*>?): Int = checkHresult(abiITfInputScope_4(ptr, ppbstrPhrases, pcCount))
    fun GetPhrase(ppbstrPhrases: CValuesRef<*>?, pcCount: CValuesRef<*>?): Int = memScoped { GetPhrase(ppbstrPhrases?.getPointer(this), pcCount?.getPointer(this)) }
    fun GetRegularExpression(pbstrRegExp: CPointer<*>?): Int = checkHresult(abiITfInputScope_5(ptr, pbstrRegExp))
    fun GetRegularExpression(pbstrRegExp: CValuesRef<*>?): Int = memScoped { GetRegularExpression(pbstrRegExp?.getPointer(this)) }
    fun GetSRGS(pbstrSRGS: CPointer<*>?): Int = checkHresult(abiITfInputScope_6(ptr, pbstrSRGS))
    fun GetSRGS(pbstrSRGS: CValuesRef<*>?): Int = memScoped { GetSRGS(pbstrSRGS?.getPointer(this)) }
    fun GetXML(pbstrXML: CPointer<*>?): Int = checkHresult(abiITfInputScope_7(ptr, pbstrXML))
    fun GetXML(pbstrXML: CValuesRef<*>?): Int = memScoped { GetXML(pbstrXML?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfde1eaeeu, 0x6924u, 0x4cdfu, 0x91e7da38cff5559duL)
    }
}

interface ITfInputScopeImpl {
    fun GetInputScopes(pprgInputScopes: COpaquePointer?, pcCount: COpaquePointer?): Int
    fun GetPhrase(ppbstrPhrases: COpaquePointer?, pcCount: COpaquePointer?): Int
    fun GetRegularExpression(pbstrRegExp: COpaquePointer?): Int
    fun GetSRGS(pbstrSRGS: COpaquePointer?): Int
    fun GetXML(pbstrXML: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfde1eaeeu, 0x6924u, 0x4cdfu, 0x91e7da38cff5559duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfde1eaeeu, 0x6924u, 0x4cdfu, 0x91e7da38cff5559duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputScopeImpl).GetInputScopes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputScopeImpl).GetPhrase(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScopeImpl).GetRegularExpression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScopeImpl).GetSRGS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScopeImpl).GetXML(a0) } },
            ))
        }
    }
}

private fun abiITfInputScope2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfInputScope2(ptr: COpaquePointer) : ITfInputScope(ptr) {
    fun EnumWordList(ppEnumString: CPointer<*>?): Int = checkHresult(abiITfInputScope2_8(ptr, ppEnumString))
    fun EnumWordList(ppEnumString: CValuesRef<*>?): Int = memScoped { EnumWordList(ppEnumString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5731eaa0u, 0x6bc2u, 0x4681u, 0xa53292fbb74d7c41uL)
    }
}

interface ITfInputScope2Impl : ITfInputScopeImpl {
    fun EnumWordList(ppEnumString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5731eaa0u, 0x6bc2u, 0x4681u, 0xa53292fbb74d7c41uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5731eaa0u, 0x6bc2u, 0x4681u, 0xa53292fbb74d7c41uL), guidOf(0xfde1eaeeu, 0x6924u, 0x4cdfu, 0x91e7da38cff5559duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputScope2Impl).GetInputScopes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfInputScope2Impl).GetPhrase(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScope2Impl).GetRegularExpression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScope2Impl).GetSRGS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScope2Impl).GetXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfInputScope2Impl).EnumWordList(a0) } },
            ))
        }
    }
}

private fun abiITfInsertAtSelection_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3, address(a4))

private fun abiITfInsertAtSelection_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class ITfInsertAtSelection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InsertTextAtSelection(ec: UInt, dwFlags: UInt, pchText: CPointer<*>?, cch: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITfInsertAtSelection_3(ptr, ec, dwFlags, pchText, cch, ppRange))
    fun InsertTextAtSelection(ec: UInt, dwFlags: UInt, pchText: CValuesRef<*>?, cch: Int, ppRange: CValuesRef<*>?): Int = memScoped { InsertTextAtSelection(ec, dwFlags, pchText?.getPointer(this), cch, ppRange?.getPointer(this)) }
    fun InsertEmbeddedAtSelection(ec: UInt, dwFlags: UInt, pDataObject: CPointer<*>?, ppRange: CPointer<*>?): Int = checkHresult(abiITfInsertAtSelection_4(ptr, ec, dwFlags, pDataObject, ppRange))
    fun InsertEmbeddedAtSelection(ec: UInt, dwFlags: UInt, pDataObject: CValuesRef<*>?, ppRange: CValuesRef<*>?): Int = memScoped { InsertEmbeddedAtSelection(ec, dwFlags, pDataObject?.getPointer(this), ppRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ce16bau, 0x3014u, 0x41c1u, 0x9cebfade1446ac6cuL)
    }
}

interface ITfInsertAtSelectionImpl {
    fun InsertTextAtSelection(ec: UInt, dwFlags: UInt, pchText: COpaquePointer?, cch: Int, ppRange: COpaquePointer?): Int
    fun InsertEmbeddedAtSelection(ec: UInt, dwFlags: UInt, pDataObject: COpaquePointer?, ppRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ce16bau, 0x3014u, 0x41c1u, 0x9cebfade1446ac6cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55ce16bau, 0x3014u, 0x41c1u, 0x9cebfade1446ac6cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ITfInsertAtSelectionImpl).InsertTextAtSelection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfInsertAtSelectionImpl).InsertEmbeddedAtSelection(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfIntegratableCandidateListUIElement_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiITfIntegratableCandidateListUIElement_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfIntegratableCandidateListUIElement_5(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfIntegratableCandidateListUIElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfIntegratableCandidateListUIElement_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfIntegratableCandidateListUIElement(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIntegrationStyle(guidIntegrationStyle: CValue<GUID>): Int = checkHresult(abiITfIntegratableCandidateListUIElement_3(ptr, guidIntegrationStyle))
    fun GetSelectionStyle(ptfSelectionStyle: CPointer<*>?): Int = checkHresult(abiITfIntegratableCandidateListUIElement_4(ptr, ptfSelectionStyle))
    fun GetSelectionStyle(ptfSelectionStyle: CValuesRef<*>?): Int = memScoped { GetSelectionStyle(ptfSelectionStyle?.getPointer(this)) }
    fun OnKeyDown(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfIntegratableCandidateListUIElement_5(ptr, wParam, lParam, pfEaten))
    fun OnKeyDown(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnKeyDown(wParam, lParam, pfEaten?.getPointer(this)) }
    fun ShowCandidateNumbers(pfShow: CPointer<*>?): Int = checkHresult(abiITfIntegratableCandidateListUIElement_6(ptr, pfShow))
    fun ShowCandidateNumbers(pfShow: CValuesRef<*>?): Int = memScoped { ShowCandidateNumbers(pfShow?.getPointer(this)) }
    fun FinalizeExactCompositionString(): Int = checkHresult(abiITfIntegratableCandidateListUIElement_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7a6f54fu, 0xb180u, 0x416fu, 0xb2bf7bf2e4683d7buL)
    }
}

interface ITfIntegratableCandidateListUIElementImpl {
    fun GetSelectionStyle(ptfSelectionStyle: COpaquePointer?): Int
    fun OnKeyDown(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun ShowCandidateNumbers(pfShow: COpaquePointer?): Int
    fun FinalizeExactCompositionString(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7a6f54fu, 0xb180u, 0x416fu, 0xb2bf7bf2e4683d7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7a6f54fu, 0xb180u, 0x416fu, 0xb2bf7bf2e4683d7buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfIntegratableCandidateListUIElementImpl).GetSelectionStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfIntegratableCandidateListUIElementImpl).OnKeyDown(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfIntegratableCandidateListUIElementImpl).ShowCandidateNumbers(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfIntegratableCandidateListUIElementImpl).FinalizeExactCompositionString() } },
            ))
        }
    }
}

private fun abiITfKeyEventSink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITfKeyEventSink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3))

private fun abiITfKeyEventSink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3))

private fun abiITfKeyEventSink_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3))

private fun abiITfKeyEventSink_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3))

private fun abiITfKeyEventSink_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITfKeyEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSetFocus(fForeground: Int): Int = checkHresult(abiITfKeyEventSink_3(ptr, fForeground))
    fun OnTestKeyDown(pic: CPointer<*>?, wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeyEventSink_4(ptr, pic, wParam, lParam, pfEaten))
    fun OnTestKeyDown(pic: CValuesRef<*>?, wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnTestKeyDown(pic?.getPointer(this), wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnTestKeyUp(pic: CPointer<*>?, wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeyEventSink_5(ptr, pic, wParam, lParam, pfEaten))
    fun OnTestKeyUp(pic: CValuesRef<*>?, wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnTestKeyUp(pic?.getPointer(this), wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnKeyDown(pic: CPointer<*>?, wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeyEventSink_6(ptr, pic, wParam, lParam, pfEaten))
    fun OnKeyDown(pic: CValuesRef<*>?, wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnKeyDown(pic?.getPointer(this), wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnKeyUp(pic: CPointer<*>?, wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeyEventSink_7(ptr, pic, wParam, lParam, pfEaten))
    fun OnKeyUp(pic: CValuesRef<*>?, wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { OnKeyUp(pic?.getPointer(this), wParam, lParam, pfEaten?.getPointer(this)) }
    fun OnPreservedKey(pic: CPointer<*>?, rguid: CPointer<*>?, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeyEventSink_8(ptr, pic, rguid, pfEaten))
    fun OnPreservedKey(pic: CValuesRef<*>?, rguid: CValuesRef<*>?, pfEaten: CValuesRef<*>?): Int = memScoped { OnPreservedKey(pic?.getPointer(this), rguid?.getPointer(this), pfEaten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f5u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfKeyEventSinkImpl {
    fun OnSetFocus(fForeground: Int): Int
    fun OnTestKeyDown(pic: COpaquePointer?, wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnTestKeyUp(pic: COpaquePointer?, wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnKeyDown(pic: COpaquePointer?, wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnKeyUp(pic: COpaquePointer?, wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun OnPreservedKey(pic: COpaquePointer?, rguid: COpaquePointer?, pfEaten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f5u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e7f5u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfKeyEventSinkImpl).OnSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITfKeyEventSinkImpl).OnTestKeyDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITfKeyEventSinkImpl).OnTestKeyUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITfKeyEventSinkImpl).OnKeyDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITfKeyEventSinkImpl).OnKeyUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfKeyEventSinkImpl).OnPreservedKey(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfKeyTraceEventSink_3(self: COpaquePointer?, a0: ULong, a1: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiITfKeyTraceEventSink_4(self: COpaquePointer?, a0: ULong, a1: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1)

open class ITfKeyTraceEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnKeyTraceDown(wParam: ULong, lParam: Long): Int = checkHresult(abiITfKeyTraceEventSink_3(ptr, wParam, lParam))
    fun OnKeyTraceUp(wParam: ULong, lParam: Long): Int = checkHresult(abiITfKeyTraceEventSink_4(ptr, wParam, lParam))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cd4c13bu, 0x1c36u, 0x4191u, 0xa70a7f3e611f367duL)
    }
}

interface ITfKeyTraceEventSinkImpl {
    fun OnKeyTraceDown(wParam: ULong, lParam: Long): Int
    fun OnKeyTraceUp(wParam: ULong, lParam: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cd4c13bu, 0x1c36u, 0x4191u, 0xa70a7f3e611f367duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cd4c13bu, 0x1c36u, 0x4191u, 0xa70a7f3e611f367duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long -> implemented(self) { (it as ITfKeyTraceEventSinkImpl).OnKeyTraceDown(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long -> implemented(self) { (it as ITfKeyTraceEventSinkImpl).OnKeyTraceUp(a0, a1) } },
            ))
        }
    }
}

private fun abiITfKeystrokeMgr_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiITfKeystrokeMgr_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfKeystrokeMgr_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfKeystrokeMgr_6(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfKeystrokeMgr_7(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfKeystrokeMgr_8(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfKeystrokeMgr_9(self: COpaquePointer?, a0: ULong, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiITfKeystrokeMgr_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfKeystrokeMgr_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfKeystrokeMgr_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt())

private fun abiITfKeystrokeMgr_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfKeystrokeMgr_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiITfKeystrokeMgr_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfKeystrokeMgr_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITfKeystrokeMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseKeyEventSink(tid: UInt, pSink: CPointer<*>?, fForeground: Int): Int = checkHresult(abiITfKeystrokeMgr_3(ptr, tid, pSink, fForeground))
    fun AdviseKeyEventSink(tid: UInt, pSink: CValuesRef<*>?, fForeground: Int): Int = memScoped { AdviseKeyEventSink(tid, pSink?.getPointer(this), fForeground) }
    fun UnadviseKeyEventSink(tid: UInt): Int = checkHresult(abiITfKeystrokeMgr_4(ptr, tid))
    fun GetForeground(pclsid: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_5(ptr, pclsid))
    fun GetForeground(pclsid: CValuesRef<*>?): Int = memScoped { GetForeground(pclsid?.getPointer(this)) }
    fun TestKeyDown(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_6(ptr, wParam, lParam, pfEaten))
    fun TestKeyDown(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { TestKeyDown(wParam, lParam, pfEaten?.getPointer(this)) }
    fun TestKeyUp(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_7(ptr, wParam, lParam, pfEaten))
    fun TestKeyUp(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { TestKeyUp(wParam, lParam, pfEaten?.getPointer(this)) }
    fun KeyDown(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_8(ptr, wParam, lParam, pfEaten))
    fun KeyDown(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { KeyDown(wParam, lParam, pfEaten?.getPointer(this)) }
    fun KeyUp(wParam: ULong, lParam: Long, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_9(ptr, wParam, lParam, pfEaten))
    fun KeyUp(wParam: ULong, lParam: Long, pfEaten: CValuesRef<*>?): Int = memScoped { KeyUp(wParam, lParam, pfEaten?.getPointer(this)) }
    fun GetPreservedKey(pic: CPointer<*>?, pprekey: CPointer<*>?, pguid: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_10(ptr, pic, pprekey, pguid))
    fun GetPreservedKey(pic: CValuesRef<*>?, pprekey: CValuesRef<*>?, pguid: CValuesRef<*>?): Int = memScoped { GetPreservedKey(pic?.getPointer(this), pprekey?.getPointer(this), pguid?.getPointer(this)) }
    fun IsPreservedKey(rguid: CPointer<*>?, pprekey: CPointer<*>?, pfRegistered: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_11(ptr, rguid, pprekey, pfRegistered))
    fun IsPreservedKey(rguid: CValuesRef<*>?, pprekey: CValuesRef<*>?, pfRegistered: CValuesRef<*>?): Int = memScoped { IsPreservedKey(rguid?.getPointer(this), pprekey?.getPointer(this), pfRegistered?.getPointer(this)) }
    fun PreserveKey(tid: UInt, rguid: CPointer<*>?, prekey: CPointer<*>?, pchDesc: CPointer<*>?, cchDesc: UInt): Int = checkHresult(abiITfKeystrokeMgr_12(ptr, tid, rguid, prekey, pchDesc, cchDesc))
    fun PreserveKey(tid: UInt, rguid: CValuesRef<*>?, prekey: CValuesRef<*>?, pchDesc: CValuesRef<*>?, cchDesc: UInt): Int = memScoped { PreserveKey(tid, rguid?.getPointer(this), prekey?.getPointer(this), pchDesc?.getPointer(this), cchDesc) }
    fun UnpreserveKey(rguid: CPointer<*>?, pprekey: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_13(ptr, rguid, pprekey))
    fun UnpreserveKey(rguid: CValuesRef<*>?, pprekey: CValuesRef<*>?): Int = memScoped { UnpreserveKey(rguid?.getPointer(this), pprekey?.getPointer(this)) }
    fun SetPreservedKeyDescription(rguid: CPointer<*>?, pchDesc: CPointer<*>?, cchDesc: UInt): Int = checkHresult(abiITfKeystrokeMgr_14(ptr, rguid, pchDesc, cchDesc))
    fun SetPreservedKeyDescription(rguid: CValuesRef<*>?, pchDesc: CValuesRef<*>?, cchDesc: UInt): Int = memScoped { SetPreservedKeyDescription(rguid?.getPointer(this), pchDesc?.getPointer(this), cchDesc) }
    fun GetPreservedKeyDescription(rguid: CPointer<*>?, pbstrDesc: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_15(ptr, rguid, pbstrDesc))
    fun GetPreservedKeyDescription(rguid: CValuesRef<*>?, pbstrDesc: CValuesRef<*>?): Int = memScoped { GetPreservedKeyDescription(rguid?.getPointer(this), pbstrDesc?.getPointer(this)) }
    fun SimulatePreservedKey(pic: CPointer<*>?, rguid: CPointer<*>?, pfEaten: CPointer<*>?): Int = checkHresult(abiITfKeystrokeMgr_16(ptr, pic, rguid, pfEaten))
    fun SimulatePreservedKey(pic: CValuesRef<*>?, rguid: CValuesRef<*>?, pfEaten: CValuesRef<*>?): Int = memScoped { SimulatePreservedKey(pic?.getPointer(this), rguid?.getPointer(this), pfEaten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f0u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfKeystrokeMgrImpl {
    fun AdviseKeyEventSink(tid: UInt, pSink: COpaquePointer?, fForeground: Int): Int
    fun UnadviseKeyEventSink(tid: UInt): Int
    fun GetForeground(pclsid: COpaquePointer?): Int
    fun TestKeyDown(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun TestKeyUp(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun KeyDown(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun KeyUp(wParam: ULong, lParam: Long, pfEaten: COpaquePointer?): Int
    fun GetPreservedKey(pic: COpaquePointer?, pprekey: COpaquePointer?, pguid: COpaquePointer?): Int
    fun IsPreservedKey(rguid: COpaquePointer?, pprekey: COpaquePointer?, pfRegistered: COpaquePointer?): Int
    fun PreserveKey(tid: UInt, rguid: COpaquePointer?, prekey: COpaquePointer?, pchDesc: COpaquePointer?, cchDesc: UInt): Int
    fun UnpreserveKey(rguid: COpaquePointer?, pprekey: COpaquePointer?): Int
    fun SetPreservedKeyDescription(rguid: COpaquePointer?, pchDesc: COpaquePointer?, cchDesc: UInt): Int
    fun GetPreservedKeyDescription(rguid: COpaquePointer?, pbstrDesc: COpaquePointer?): Int
    fun SimulatePreservedKey(pic: COpaquePointer?, rguid: COpaquePointer?, pfEaten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f0u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e7f0u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfKeystrokeMgrImpl).AdviseKeyEventSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfKeystrokeMgrImpl).UnadviseKeyEventSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).GetForeground(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).TestKeyDown(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).TestKeyUp(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).KeyDown(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).KeyUp(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).GetPreservedKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).IsPreservedKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ITfKeystrokeMgrImpl).PreserveKey(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).UnpreserveKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITfKeystrokeMgrImpl).SetPreservedKeyDescription(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).GetPreservedKeyDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfKeystrokeMgrImpl).SimulatePreservedKey(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfLMLattice_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfLMLattice_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITfLMLattice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryType(rguidType: CPointer<*>?, pfSupported: CPointer<*>?): Int = checkHresult(abiITfLMLattice_3(ptr, rguidType, pfSupported))
    fun QueryType(rguidType: CValuesRef<*>?, pfSupported: CValuesRef<*>?): Int = memScoped { QueryType(rguidType?.getPointer(this), pfSupported?.getPointer(this)) }
    fun EnumLatticeElements(dwFrameStart: UInt, rguidType: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiITfLMLattice_4(ptr, dwFrameStart, rguidType, ppEnum))
    fun EnumLatticeElements(dwFrameStart: UInt, rguidType: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumLatticeElements(dwFrameStart, rguidType?.getPointer(this), ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4236675u, 0xa5bfu, 0x4570u, 0x9d425d6d7b02d59buL)
    }
}

interface ITfLMLatticeImpl {
    fun QueryType(rguidType: COpaquePointer?, pfSupported: COpaquePointer?): Int
    fun EnumLatticeElements(dwFrameStart: UInt, rguidType: COpaquePointer?, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4236675u, 0xa5bfu, 0x4570u, 0x9d425d6d7b02d59buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4236675u, 0xa5bfu, 0x4570u, 0x9d425d6d7b02d59buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfLMLatticeImpl).QueryType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLMLatticeImpl).EnumLatticeElements(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfLangBarEventSink_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarEventSink_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarEventSink_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarEventSink_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: ULong, a3: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toLong(), a3)

private fun abiITfLangBarEventSink_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarEventSink_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITfLangBarEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSetFocus(dwThreadId: UInt): Int = checkHresult(abiITfLangBarEventSink_3(ptr, dwThreadId))
    fun OnThreadTerminate(dwThreadId: UInt): Int = checkHresult(abiITfLangBarEventSink_4(ptr, dwThreadId))
    fun OnThreadItemChange(dwThreadId: UInt): Int = checkHresult(abiITfLangBarEventSink_5(ptr, dwThreadId))
    fun OnModalInput(dwThreadId: UInt, uMsg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiITfLangBarEventSink_6(ptr, dwThreadId, uMsg, wParam, lParam))
    fun ShowFloating(dwFlags: UInt): Int = checkHresult(abiITfLangBarEventSink_7(ptr, dwFlags))
    fun GetItemFloatingRect(dwThreadId: UInt, rguid: CPointer<*>?, prc: CPointer<*>?): Int = checkHresult(abiITfLangBarEventSink_8(ptr, dwThreadId, rguid, prc))
    fun GetItemFloatingRect(dwThreadId: UInt, rguid: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { GetItemFloatingRect(dwThreadId, rguid?.getPointer(this), prc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18a4e900u, 0xe0aeu, 0x11d2u, 0xafdd00105a2799b5uL)
    }
}

interface ITfLangBarEventSinkImpl {
    fun OnSetFocus(dwThreadId: UInt): Int
    fun OnThreadTerminate(dwThreadId: UInt): Int
    fun OnThreadItemChange(dwThreadId: UInt): Int
    fun OnModalInput(dwThreadId: UInt, uMsg: UInt, wParam: ULong, lParam: Long): Int
    fun ShowFloating(dwFlags: UInt): Int
    fun GetItemFloatingRect(dwThreadId: UInt, rguid: COpaquePointer?, prc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18a4e900u, 0xe0aeu, 0x11d2u, 0xafdd00105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18a4e900u, 0xe0aeu, 0x11d2u, 0xafdd00105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarEventSinkImpl).OnSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarEventSinkImpl).OnThreadTerminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarEventSinkImpl).OnThreadItemChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ITfLangBarEventSinkImpl).OnModalInput(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarEventSinkImpl).ShowFloating(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLangBarEventSinkImpl).GetItemFloatingRect(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfLangBarItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItem_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITfLangBarItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfLangBarItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInfo(pInfo: CPointer<*>?): Int = checkHresult(abiITfLangBarItem_3(ptr, pInfo))
    fun GetInfo(pInfo: CValuesRef<*>?): Int = memScoped { GetInfo(pInfo?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiITfLangBarItem_4(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun Show(fShow: Int): Int = checkHresult(abiITfLangBarItem_5(ptr, fShow))
    fun GetTooltipString(pbstrToolTip: CPointer<*>?): Int = checkHresult(abiITfLangBarItem_6(ptr, pbstrToolTip))
    fun GetTooltipString(pbstrToolTip: CValuesRef<*>?): Int = memScoped { GetTooltipString(pbstrToolTip?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)
    }
}

interface ITfLangBarItemImpl {
    fun GetInfo(pInfo: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun Show(fShow: Int): Int
    fun GetTooltipString(pbstrToolTip: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfLangBarItemImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemImpl).GetTooltipString(a0) } },
            ))
        }
    }
}

private fun abiITfLangBarItemBalloon_7(self: COpaquePointer?, a0: Int, a1: CValue<platform.windows.POINT>, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<platform.windows.POINT>()), address(a2)) }

private fun abiITfLangBarItemBalloon_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfLangBarItemBalloon_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfLangBarItemBalloon(ptr: COpaquePointer) : ITfLangBarItem(ptr) {
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBalloon_7(ptr, click, pt, prcArea))
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CValuesRef<*>?): Int = memScoped { OnClick(click, pt, prcArea?.getPointer(this)) }
    fun GetPreferredSize(pszDefault: CPointer<*>?, psz: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBalloon_8(ptr, pszDefault, psz))
    fun GetPreferredSize(pszDefault: CValuesRef<*>?, psz: CValuesRef<*>?): Int = memScoped { GetPreferredSize(pszDefault?.getPointer(this), psz?.getPointer(this)) }
    fun GetBalloonInfo(pInfo: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBalloon_9(ptr, pInfo))
    fun GetBalloonInfo(pInfo: CValuesRef<*>?): Int = memScoped { GetBalloonInfo(pInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2d285u, 0xd3c7u, 0x4b7bu, 0xb5b5d97411d0c283uL)
    }
}

interface ITfLangBarItemBalloonImpl : ITfLangBarItemImpl {
    fun GetPreferredSize(pszDefault: COpaquePointer?, psz: COpaquePointer?): Int
    fun GetBalloonInfo(pInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2d285u, 0xd3c7u, 0x4b7bu, 0xb5b5d97411d0c283uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c2d285u, 0xd3c7u, 0x4b7bu, 0xb5b5d97411d0c283uL), guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBalloonImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBalloonImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfLangBarItemBalloonImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBalloonImpl).GetTooltipString(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBalloonImpl).GetPreferredSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBalloonImpl).GetBalloonInfo(a0) } },
            ))
        }
    }
}

private fun abiITfLangBarItemBitmap_7(self: COpaquePointer?, a0: Int, a1: CValue<platform.windows.POINT>, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<platform.windows.POINT>()), address(a2)) }

private fun abiITfLangBarItemBitmap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfLangBarItemBitmap_9(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4))

open class ITfLangBarItemBitmap(ptr: COpaquePointer) : ITfLangBarItem(ptr) {
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmap_7(ptr, click, pt, prcArea))
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CValuesRef<*>?): Int = memScoped { OnClick(click, pt, prcArea?.getPointer(this)) }
    fun GetPreferredSize(pszDefault: CPointer<*>?, psz: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmap_8(ptr, pszDefault, psz))
    fun GetPreferredSize(pszDefault: CValuesRef<*>?, psz: CValuesRef<*>?): Int = memScoped { GetPreferredSize(pszDefault?.getPointer(this), psz?.getPointer(this)) }
    fun DrawBitmap(bmWidth: Int, bmHeight: Int, dwFlags: UInt, phbmp: CPointer<*>?, phbmpMask: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmap_9(ptr, bmWidth, bmHeight, dwFlags, phbmp, phbmpMask))
    fun DrawBitmap(bmWidth: Int, bmHeight: Int, dwFlags: UInt, phbmp: CValuesRef<*>?, phbmpMask: CValuesRef<*>?): Int = memScoped { DrawBitmap(bmWidth, bmHeight, dwFlags, phbmp?.getPointer(this), phbmpMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73830352u, 0xd722u, 0x4179u, 0xada5f045c98df355uL)
    }
}

interface ITfLangBarItemBitmapImpl : ITfLangBarItemImpl {
    fun GetPreferredSize(pszDefault: COpaquePointer?, psz: COpaquePointer?): Int
    fun DrawBitmap(bmWidth: Int, bmHeight: Int, dwFlags: UInt, phbmp: COpaquePointer?, phbmpMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73830352u, 0xd722u, 0x4179u, 0xada5f045c98df355uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73830352u, 0xd722u, 0x4179u, 0xada5f045c98df355uL), guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfLangBarItemBitmapImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapImpl).GetTooltipString(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapImpl).GetPreferredSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapImpl).DrawBitmap(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiITfLangBarItemBitmapButton_7(self: COpaquePointer?, a0: Int, a1: CValue<platform.windows.POINT>, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<platform.windows.POINT>()), address(a2)) }

private fun abiITfLangBarItemBitmapButton_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemBitmapButton_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarItemBitmapButton_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfLangBarItemBitmapButton_11(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4))

private fun abiITfLangBarItemBitmapButton_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfLangBarItemBitmapButton(ptr: COpaquePointer) : ITfLangBarItem(ptr) {
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmapButton_7(ptr, click, pt, prcArea))
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CValuesRef<*>?): Int = memScoped { OnClick(click, pt, prcArea?.getPointer(this)) }
    fun InitMenu(pMenu: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmapButton_8(ptr, pMenu))
    fun InitMenu(pMenu: CValuesRef<*>?): Int = memScoped { InitMenu(pMenu?.getPointer(this)) }
    fun OnMenuSelect(wID: UInt): Int = checkHresult(abiITfLangBarItemBitmapButton_9(ptr, wID))
    fun GetPreferredSize(pszDefault: CPointer<*>?, psz: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmapButton_10(ptr, pszDefault, psz))
    fun GetPreferredSize(pszDefault: CValuesRef<*>?, psz: CValuesRef<*>?): Int = memScoped { GetPreferredSize(pszDefault?.getPointer(this), psz?.getPointer(this)) }
    fun DrawBitmap(bmWidth: Int, bmHeight: Int, dwFlags: UInt, phbmp: CPointer<*>?, phbmpMask: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmapButton_11(ptr, bmWidth, bmHeight, dwFlags, phbmp, phbmpMask))
    fun DrawBitmap(bmWidth: Int, bmHeight: Int, dwFlags: UInt, phbmp: CValuesRef<*>?, phbmpMask: CValuesRef<*>?): Int = memScoped { DrawBitmap(bmWidth, bmHeight, dwFlags, phbmp?.getPointer(this), phbmpMask?.getPointer(this)) }
    fun GetText(pbstrText: CPointer<*>?): Int = checkHresult(abiITfLangBarItemBitmapButton_12(ptr, pbstrText))
    fun GetText(pbstrText: CValuesRef<*>?): Int = memScoped { GetText(pbstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa26a0525u, 0x3faeu, 0x4fa0u, 0x89ee88a964f9f1b5uL)
    }
}

interface ITfLangBarItemBitmapButtonImpl : ITfLangBarItemImpl {
    fun InitMenu(pMenu: COpaquePointer?): Int
    fun OnMenuSelect(wID: UInt): Int
    fun GetPreferredSize(pszDefault: COpaquePointer?, psz: COpaquePointer?): Int
    fun DrawBitmap(bmWidth: Int, bmHeight: Int, dwFlags: UInt, phbmp: COpaquePointer?, phbmpMask: COpaquePointer?): Int
    fun GetText(pbstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa26a0525u, 0x3faeu, 0x4fa0u, 0x89ee88a964f9f1b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa26a0525u, 0x3faeu, 0x4fa0u, 0x89ee88a964f9f1b5uL), guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).GetTooltipString(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).InitMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).OnMenuSelect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).GetPreferredSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).DrawBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemBitmapButtonImpl).GetText(a0) } },
            ))
        }
    }
}

private fun abiITfLangBarItemButton_7(self: COpaquePointer?, a0: Int, a1: CValue<platform.windows.POINT>, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<platform.windows.POINT>()), address(a2)) }

private fun abiITfLangBarItemButton_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemButton_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarItemButton_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemButton_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfLangBarItemButton(ptr: COpaquePointer) : ITfLangBarItem(ptr) {
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CPointer<*>?): Int = checkHresult(abiITfLangBarItemButton_7(ptr, click, pt, prcArea))
    fun OnClick(click: Int, pt: CValue<platform.windows.POINT>, prcArea: CValuesRef<*>?): Int = memScoped { OnClick(click, pt, prcArea?.getPointer(this)) }
    fun InitMenu(pMenu: CPointer<*>?): Int = checkHresult(abiITfLangBarItemButton_8(ptr, pMenu))
    fun InitMenu(pMenu: CValuesRef<*>?): Int = memScoped { InitMenu(pMenu?.getPointer(this)) }
    fun OnMenuSelect(wID: UInt): Int = checkHresult(abiITfLangBarItemButton_9(ptr, wID))
    fun GetIcon(phIcon: CPointer<*>?): Int = checkHresult(abiITfLangBarItemButton_10(ptr, phIcon))
    fun GetIcon(phIcon: CValuesRef<*>?): Int = memScoped { GetIcon(phIcon?.getPointer(this)) }
    fun GetText(pbstrText: CPointer<*>?): Int = checkHresult(abiITfLangBarItemButton_11(ptr, pbstrText))
    fun GetText(pbstrText: CValuesRef<*>?): Int = memScoped { GetText(pbstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28c7f1d0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)
    }
}

interface ITfLangBarItemButtonImpl : ITfLangBarItemImpl {
    fun InitMenu(pMenu: COpaquePointer?): Int
    fun OnMenuSelect(wID: UInt): Int
    fun GetIcon(phIcon: COpaquePointer?): Int
    fun GetText(pbstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28c7f1d0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28c7f1d0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL), guidOf(0x73540d69u, 0xedebu, 0x4ee9u, 0x96c923aa30b25916uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemButtonImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemButtonImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfLangBarItemButtonImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemButtonImpl).GetTooltipString(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemButtonImpl).InitMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarItemButtonImpl).OnMenuSelect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemButtonImpl).GetIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemButtonImpl).GetText(a0) } },
            ))
        }
    }
}

private fun abiITfLangBarItemMgr_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemMgr_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfLangBarItemMgr_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemMgr_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemMgr_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfLangBarItemMgr_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarItemMgr_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfLangBarItemMgr_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfLangBarItemMgr_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfLangBarItemMgr_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiITfLangBarItemMgr_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiITfLangBarItemMgr_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfLangBarItemMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumItems(ppEnum: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_3(ptr, ppEnum))
    fun EnumItems(ppEnum: CValuesRef<*>?): Int = memScoped { EnumItems(ppEnum?.getPointer(this)) }
    fun GetItem(rguid: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_4(ptr, rguid, ppItem))
    fun GetItem(rguid: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { GetItem(rguid?.getPointer(this), ppItem?.getPointer(this)) }
    fun AddItem(punk: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_5(ptr, punk))
    fun AddItem(punk: CValuesRef<*>?): Int = memScoped { AddItem(punk?.getPointer(this)) }
    fun RemoveItem(punk: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_6(ptr, punk))
    fun RemoveItem(punk: CValuesRef<*>?): Int = memScoped { RemoveItem(punk?.getPointer(this)) }
    fun AdviseItemSink(punk: CPointer<*>?, pdwCookie: CPointer<*>?, rguidItem: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_7(ptr, punk, pdwCookie, rguidItem))
    fun AdviseItemSink(punk: CValuesRef<*>?, pdwCookie: CValuesRef<*>?, rguidItem: CValuesRef<*>?): Int = memScoped { AdviseItemSink(punk?.getPointer(this), pdwCookie?.getPointer(this), rguidItem?.getPointer(this)) }
    fun UnadviseItemSink(dwCookie: UInt): Int = checkHresult(abiITfLangBarItemMgr_8(ptr, dwCookie))
    fun GetItemFloatingRect(dwThreadId: UInt, rguid: CPointer<*>?, prc: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_9(ptr, dwThreadId, rguid, prc))
    fun GetItemFloatingRect(dwThreadId: UInt, rguid: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { GetItemFloatingRect(dwThreadId, rguid?.getPointer(this), prc?.getPointer(this)) }
    fun GetItemsStatus(ulCount: UInt, prgguid: CPointer<*>?, pdwStatus: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_10(ptr, ulCount, prgguid, pdwStatus))
    fun GetItemsStatus(ulCount: UInt, prgguid: CValuesRef<*>?, pdwStatus: CValuesRef<*>?): Int = memScoped { GetItemsStatus(ulCount, prgguid?.getPointer(this), pdwStatus?.getPointer(this)) }
    fun GetItemNum(pulCount: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_11(ptr, pulCount))
    fun GetItemNum(pulCount: CValuesRef<*>?): Int = memScoped { GetItemNum(pulCount?.getPointer(this)) }
    fun GetItems(ulCount: UInt, ppItem: CPointer<*>?, pInfo: CPointer<*>?, pdwStatus: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_12(ptr, ulCount, ppItem, pInfo, pdwStatus, pcFetched))
    fun GetItems(ulCount: UInt, ppItem: CValuesRef<*>?, pInfo: CValuesRef<*>?, pdwStatus: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { GetItems(ulCount, ppItem?.getPointer(this), pInfo?.getPointer(this), pdwStatus?.getPointer(this), pcFetched?.getPointer(this)) }
    fun AdviseItemsSink(ulCount: UInt, ppunk: CPointer<*>?, pguidItem: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_13(ptr, ulCount, ppunk, pguidItem, pdwCookie))
    fun AdviseItemsSink(ulCount: UInt, ppunk: CValuesRef<*>?, pguidItem: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AdviseItemsSink(ulCount, ppunk?.getPointer(this), pguidItem?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnadviseItemsSink(ulCount: UInt, pdwCookie: CPointer<*>?): Int = checkHresult(abiITfLangBarItemMgr_14(ptr, ulCount, pdwCookie))
    fun UnadviseItemsSink(ulCount: UInt, pdwCookie: CValuesRef<*>?): Int = memScoped { UnadviseItemsSink(ulCount, pdwCookie?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba468c55u, 0x9956u, 0x4fb1u, 0xa59d52a7dd7cc6aauL)
    }
}

interface ITfLangBarItemMgrImpl {
    fun EnumItems(ppEnum: COpaquePointer?): Int
    fun GetItem(rguid: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun AddItem(punk: COpaquePointer?): Int
    fun RemoveItem(punk: COpaquePointer?): Int
    fun AdviseItemSink(punk: COpaquePointer?, pdwCookie: COpaquePointer?, rguidItem: COpaquePointer?): Int
    fun UnadviseItemSink(dwCookie: UInt): Int
    fun GetItemFloatingRect(dwThreadId: UInt, rguid: COpaquePointer?, prc: COpaquePointer?): Int
    fun GetItemsStatus(ulCount: UInt, prgguid: COpaquePointer?, pdwStatus: COpaquePointer?): Int
    fun GetItemNum(pulCount: COpaquePointer?): Int
    fun GetItems(ulCount: UInt, ppItem: COpaquePointer?, pInfo: COpaquePointer?, pdwStatus: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun AdviseItemsSink(ulCount: UInt, ppunk: COpaquePointer?, pguidItem: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun UnadviseItemsSink(ulCount: UInt, pdwCookie: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba468c55u, 0x9956u, 0x4fb1u, 0xa59d52a7dd7cc6aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xba468c55u, 0x9956u, 0x4fb1u, 0xa59d52a7dd7cc6aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).EnumItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).GetItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).AddItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).RemoveItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).AdviseItemSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarItemMgrImpl).UnadviseItemSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).GetItemFloatingRect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).GetItemsStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).GetItemNum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).GetItems(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).AdviseItemsSink(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfLangBarItemMgrImpl).UnadviseItemsSink(a0, a1) } },
            ))
        }
    }
}

private fun abiITfLangBarItemSink_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfLangBarItemSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUpdate(dwFlags: UInt): Int = checkHresult(abiITfLangBarItemSink_3(ptr, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57dbe1a0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)
    }
}

interface ITfLangBarItemSinkImpl {
    fun OnUpdate(dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57dbe1a0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57dbe1a0u, 0xde25u, 0x11d2u, 0xafdd00105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarItemSinkImpl).OnUpdate(a0) } },
            ))
        }
    }
}

private fun abiITfLangBarMgr_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiITfLangBarMgr_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarMgr_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiITfLangBarMgr_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfLangBarMgr_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfLangBarMgr_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITfLangBarMgr_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiITfLangBarMgr_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfLangBarMgr_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfLangBarMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseEventSink(pSink: CPointer<*>?, hwnd: CPointer<*>?, dwFlags: UInt, pdwCookie: CPointer<*>?): Int = checkHresult(abiITfLangBarMgr_3(ptr, pSink, hwnd, dwFlags, pdwCookie))
    fun AdviseEventSink(pSink: CValuesRef<*>?, hwnd: CValuesRef<*>?, dwFlags: UInt, pdwCookie: CValuesRef<*>?): Int = memScoped { AdviseEventSink(pSink?.getPointer(this), hwnd?.getPointer(this), dwFlags, pdwCookie?.getPointer(this)) }
    fun UnadviseEventSink(dwCookie: UInt): Int = checkHresult(abiITfLangBarMgr_4(ptr, dwCookie))
    fun GetThreadMarshalInterface(dwThreadId: UInt, dwType: UInt, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiITfLangBarMgr_5(ptr, dwThreadId, dwType, riid, ppunk))
    fun GetThreadMarshalInterface(dwThreadId: UInt, dwType: UInt, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetThreadMarshalInterface(dwThreadId, dwType, riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun GetThreadLangBarItemMgr(dwThreadId: UInt, pplbi: CPointer<*>?, pdwThreadid: CPointer<*>?): Int = checkHresult(abiITfLangBarMgr_6(ptr, dwThreadId, pplbi, pdwThreadid))
    fun GetThreadLangBarItemMgr(dwThreadId: UInt, pplbi: CValuesRef<*>?, pdwThreadid: CValuesRef<*>?): Int = memScoped { GetThreadLangBarItemMgr(dwThreadId, pplbi?.getPointer(this), pdwThreadid?.getPointer(this)) }
    fun GetInputProcessorProfiles(dwThreadId: UInt, ppaip: CPointer<*>?, pdwThreadid: CPointer<*>?): Int = checkHresult(abiITfLangBarMgr_7(ptr, dwThreadId, ppaip, pdwThreadid))
    fun GetInputProcessorProfiles(dwThreadId: UInt, ppaip: CValuesRef<*>?, pdwThreadid: CValuesRef<*>?): Int = memScoped { GetInputProcessorProfiles(dwThreadId, ppaip?.getPointer(this), pdwThreadid?.getPointer(this)) }
    fun RestoreLastFocus(pdwThreadId: CPointer<*>?, fPrev: Int): Int = checkHresult(abiITfLangBarMgr_8(ptr, pdwThreadId, fPrev))
    fun RestoreLastFocus(pdwThreadId: CValuesRef<*>?, fPrev: Int): Int = memScoped { RestoreLastFocus(pdwThreadId?.getPointer(this), fPrev) }
    fun SetModalInput(pSink: CPointer<*>?, dwThreadId: UInt, dwFlags: UInt): Int = checkHresult(abiITfLangBarMgr_9(ptr, pSink, dwThreadId, dwFlags))
    fun SetModalInput(pSink: CValuesRef<*>?, dwThreadId: UInt, dwFlags: UInt): Int = memScoped { SetModalInput(pSink?.getPointer(this), dwThreadId, dwFlags) }
    fun ShowFloating(dwFlags: UInt): Int = checkHresult(abiITfLangBarMgr_10(ptr, dwFlags))
    fun GetShowFloatingStatus(pdwFlags: CPointer<*>?): Int = checkHresult(abiITfLangBarMgr_11(ptr, pdwFlags))
    fun GetShowFloatingStatus(pdwFlags: CValuesRef<*>?): Int = memScoped { GetShowFloatingStatus(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87955690u, 0xe627u, 0x11d2u, 0x8ddb00105a2799b5uL)
    }
}

interface ITfLangBarMgrImpl {
    fun AdviseEventSink(pSink: COpaquePointer?, hwnd: COpaquePointer?, dwFlags: UInt, pdwCookie: COpaquePointer?): Int
    fun UnadviseEventSink(dwCookie: UInt): Int
    fun GetThreadMarshalInterface(dwThreadId: UInt, dwType: UInt, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun GetThreadLangBarItemMgr(dwThreadId: UInt, pplbi: COpaquePointer?, pdwThreadid: COpaquePointer?): Int
    fun GetInputProcessorProfiles(dwThreadId: UInt, ppaip: COpaquePointer?, pdwThreadid: COpaquePointer?): Int
    fun RestoreLastFocus(pdwThreadId: COpaquePointer?, fPrev: Int): Int
    fun SetModalInput(pSink: COpaquePointer?, dwThreadId: UInt, dwFlags: UInt): Int
    fun ShowFloating(dwFlags: UInt): Int
    fun GetShowFloatingStatus(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87955690u, 0xe627u, 0x11d2u, 0x8ddb00105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87955690u, 0xe627u, 0x11d2u, 0x8ddb00105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITfLangBarMgrImpl).AdviseEventSink(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarMgrImpl).UnadviseEventSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfLangBarMgrImpl).GetThreadMarshalInterface(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLangBarMgrImpl).GetThreadLangBarItemMgr(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfLangBarMgrImpl).GetInputProcessorProfiles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITfLangBarMgrImpl).RestoreLastFocus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ITfLangBarMgrImpl).SetModalInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfLangBarMgrImpl).ShowFloating(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfLangBarMgrImpl).GetShowFloatingStatus(a0) } },
            ))
        }
    }
}

private fun abiITfLanguageProfileNotifySink_3(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfLanguageProfileNotifySink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfLanguageProfileNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLanguageChange(langid: UShort, pfAccept: CPointer<*>?): Int = checkHresult(abiITfLanguageProfileNotifySink_3(ptr, langid, pfAccept))
    fun OnLanguageChange(langid: UShort, pfAccept: CValuesRef<*>?): Int = memScoped { OnLanguageChange(langid, pfAccept?.getPointer(this)) }
    fun OnLanguageChanged(): Int = checkHresult(abiITfLanguageProfileNotifySink_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43c9fe15u, 0xf494u, 0x4c17u, 0x9de2b8a4ac350aa8uL)
    }
}

interface ITfLanguageProfileNotifySinkImpl {
    fun OnLanguageChange(langid: UShort, pfAccept: COpaquePointer?): Int
    fun OnLanguageChanged(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43c9fe15u, 0xf494u, 0x4c17u, 0x9de2b8a4ac350aa8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43c9fe15u, 0xf494u, 0x4c17u, 0x9de2b8a4ac350aa8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITfLanguageProfileNotifySinkImpl).OnLanguageChange(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfLanguageProfileNotifySinkImpl).OnLanguageChanged() } },
            ))
        }
    }
}

private fun abiITfMSAAControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfMSAAControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfMSAAControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SystemEnableMSAA(): Int = checkHresult(abiITfMSAAControl_3(ptr))
    fun SystemDisableMSAA(): Int = checkHresult(abiITfMSAAControl_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5f8fb3bu, 0x393fu, 0x4f7cu, 0x84cb504924c2705auL)
    }
}

interface ITfMSAAControlImpl {
    fun SystemEnableMSAA(): Int
    fun SystemDisableMSAA(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5f8fb3bu, 0x393fu, 0x4f7cu, 0x84cb504924c2705auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5f8fb3bu, 0x393fu, 0x4f7cu, 0x84cb504924c2705auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfMSAAControlImpl).SystemEnableMSAA() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfMSAAControlImpl).SystemDisableMSAA() } },
            ))
        }
    }
}

private fun abiITfMenu_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

open class ITfMenu(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddMenuItem(uId: UInt, dwFlags: UInt, hbmp: CPointer<*>?, hbmpMask: CPointer<*>?, pch: CPointer<*>?, cch: UInt, ppMenu: CPointer<*>?): Int = checkHresult(abiITfMenu_3(ptr, uId, dwFlags, hbmp, hbmpMask, pch, cch, ppMenu))
    fun AddMenuItem(uId: UInt, dwFlags: UInt, hbmp: CValuesRef<*>?, hbmpMask: CValuesRef<*>?, pch: CValuesRef<*>?, cch: UInt, ppMenu: CValuesRef<*>?): Int = memScoped { AddMenuItem(uId, dwFlags, hbmp?.getPointer(this), hbmpMask?.getPointer(this), pch?.getPointer(this), cch, ppMenu?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f8a98e4u, 0xaaa0u, 0x4f15u, 0x8c5b07e0df0a3dd8uL)
    }
}

interface ITfMenuImpl {
    fun AddMenuItem(uId: UInt, dwFlags: UInt, hbmp: COpaquePointer?, hbmpMask: COpaquePointer?, pch: COpaquePointer?, cch: UInt, ppMenu: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f8a98e4u, 0xaaa0u, 0x4f15u, 0x8c5b07e0df0a3dd8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f8a98e4u, 0xaaa0u, 0x4f15u, 0x8c5b07e0df0a3dd8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as ITfMenuImpl).AddMenuItem(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiITfMessagePump_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

private fun abiITfMessagePump_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiITfMessagePump_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

private fun abiITfMessagePump_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

open class ITfMessagePump(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PeekMessageA(pMsg: CPointer<*>?, hwnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt, pfResult: CPointer<*>?): Int = checkHresult(abiITfMessagePump_3(ptr, pMsg, hwnd, wMsgFilterMin, wMsgFilterMax, wRemoveMsg, pfResult))
    fun PeekMessageA(pMsg: CValuesRef<*>?, hwnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt, pfResult: CValuesRef<*>?): Int = memScoped { PeekMessageA(pMsg?.getPointer(this), hwnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax, wRemoveMsg, pfResult?.getPointer(this)) }
    fun GetMessageA(pMsg: CPointer<*>?, hwnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, pfResult: CPointer<*>?): Int = checkHresult(abiITfMessagePump_4(ptr, pMsg, hwnd, wMsgFilterMin, wMsgFilterMax, pfResult))
    fun GetMessageA(pMsg: CValuesRef<*>?, hwnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, pfResult: CValuesRef<*>?): Int = memScoped { GetMessageA(pMsg?.getPointer(this), hwnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax, pfResult?.getPointer(this)) }
    fun PeekMessageW(pMsg: CPointer<*>?, hwnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt, pfResult: CPointer<*>?): Int = checkHresult(abiITfMessagePump_5(ptr, pMsg, hwnd, wMsgFilterMin, wMsgFilterMax, wRemoveMsg, pfResult))
    fun PeekMessageW(pMsg: CValuesRef<*>?, hwnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt, pfResult: CValuesRef<*>?): Int = memScoped { PeekMessageW(pMsg?.getPointer(this), hwnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax, wRemoveMsg, pfResult?.getPointer(this)) }
    fun GetMessageW(pMsg: CPointer<*>?, hwnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, pfResult: CPointer<*>?): Int = checkHresult(abiITfMessagePump_6(ptr, pMsg, hwnd, wMsgFilterMin, wMsgFilterMax, pfResult))
    fun GetMessageW(pMsg: CValuesRef<*>?, hwnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, pfResult: CValuesRef<*>?): Int = memScoped { GetMessageW(pMsg?.getPointer(this), hwnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax, pfResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f1b8ad8u, 0xb6bu, 0x4874u, 0x90c5bd76011e8f7cuL)
    }
}

interface ITfMessagePumpImpl {
    fun PeekMessageA(pMsg: COpaquePointer?, hwnd: COpaquePointer?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt, pfResult: COpaquePointer?): Int
    fun GetMessageA(pMsg: COpaquePointer?, hwnd: COpaquePointer?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, pfResult: COpaquePointer?): Int
    fun PeekMessageW(pMsg: COpaquePointer?, hwnd: COpaquePointer?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt, pfResult: COpaquePointer?): Int
    fun GetMessageW(pMsg: COpaquePointer?, hwnd: COpaquePointer?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, pfResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f1b8ad8u, 0xb6bu, 0x4874u, 0x90c5bd76011e8f7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f1b8ad8u, 0xb6bu, 0x4874u, 0x90c5bd76011e8f7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ITfMessagePumpImpl).PeekMessageA(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITfMessagePumpImpl).GetMessageA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ITfMessagePumpImpl).PeekMessageW(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITfMessagePumpImpl).GetMessageW(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiITfMouseSink_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

open class ITfMouseSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnMouseEvent(uEdge: UInt, uQuadrant: UInt, dwBtnStatus: UInt, pfEaten: CPointer<*>?): Int = checkHresult(abiITfMouseSink_3(ptr, uEdge, uQuadrant, dwBtnStatus, pfEaten))
    fun OnMouseEvent(uEdge: UInt, uQuadrant: UInt, dwBtnStatus: UInt, pfEaten: CValuesRef<*>?): Int = memScoped { OnMouseEvent(uEdge, uQuadrant, dwBtnStatus, pfEaten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1adaaa2u, 0x3a24u, 0x449du, 0xac965183e7f5c217uL)
    }
}

interface ITfMouseSinkImpl {
    fun OnMouseEvent(uEdge: UInt, uQuadrant: UInt, dwBtnStatus: UInt, pfEaten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1adaaa2u, 0x3a24u, 0x449du, 0xac965183e7f5c217uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1adaaa2u, 0x3a24u, 0x449du, 0xac965183e7f5c217uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITfMouseSinkImpl).OnMouseEvent(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfMouseTracker_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfMouseTracker_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfMouseTracker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseMouseSink(range: CPointer<*>?, pSink: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiITfMouseTracker_3(ptr, range, pSink, pdwCookie))
    fun AdviseMouseSink(range: CValuesRef<*>?, pSink: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AdviseMouseSink(range?.getPointer(this), pSink?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnadviseMouseSink(dwCookie: UInt): Int = checkHresult(abiITfMouseTracker_4(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d146cdu, 0xa544u, 0x4132u, 0x925b7afa8ef322d0uL)
    }
}

interface ITfMouseTrackerImpl {
    fun AdviseMouseSink(range: COpaquePointer?, pSink: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun UnadviseMouseSink(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d146cdu, 0xa544u, 0x4132u, 0x925b7afa8ef322d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9d146cdu, 0xa544u, 0x4132u, 0x925b7afa8ef322d0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfMouseTrackerImpl).AdviseMouseSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfMouseTrackerImpl).UnadviseMouseSink(a0) } },
            ))
        }
    }
}

private fun abiITfMouseTrackerACP_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfMouseTrackerACP_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfMouseTrackerACP(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseMouseSink(range: CPointer<*>?, pSink: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiITfMouseTrackerACP_3(ptr, range, pSink, pdwCookie))
    fun AdviseMouseSink(range: CValuesRef<*>?, pSink: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AdviseMouseSink(range?.getPointer(this), pSink?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnadviseMouseSink(dwCookie: UInt): Int = checkHresult(abiITfMouseTrackerACP_4(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bdd78e2u, 0xc16eu, 0x47fdu, 0xb883ce6facc1a208uL)
    }
}

interface ITfMouseTrackerACPImpl {
    fun AdviseMouseSink(range: COpaquePointer?, pSink: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun UnadviseMouseSink(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bdd78e2u, 0xc16eu, 0x47fdu, 0xb883ce6facc1a208uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bdd78e2u, 0xc16eu, 0x47fdu, 0xb883ce6facc1a208uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfMouseTrackerACPImpl).AdviseMouseSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfMouseTrackerACPImpl).UnadviseMouseSink(a0) } },
            ))
        }
    }
}

private fun abiITfPersistentPropertyLoaderACP_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfPersistentPropertyLoaderACP(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadProperty(pHdr: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiITfPersistentPropertyLoaderACP_3(ptr, pHdr, ppStream))
    fun LoadProperty(pHdr: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { LoadProperty(pHdr?.getPointer(this), ppStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef89150u, 0x807u, 0x11d3u, 0x8df000105a2799b5uL)
    }
}

interface ITfPersistentPropertyLoaderACPImpl {
    fun LoadProperty(pHdr: COpaquePointer?, ppStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef89150u, 0x807u, 0x11d3u, 0x8df000105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ef89150u, 0x807u, 0x11d3u, 0x8df000105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfPersistentPropertyLoaderACPImpl).LoadProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiITfPreservedKeyNotifySink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfPreservedKeyNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUpdated(pprekey: CPointer<*>?): Int = checkHresult(abiITfPreservedKeyNotifySink_3(ptr, pprekey))
    fun OnUpdated(pprekey: CValuesRef<*>?): Int = memScoped { OnUpdated(pprekey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f77c993u, 0xd2b1u, 0x446eu, 0x853e5912efc8a286uL)
    }
}

interface ITfPreservedKeyNotifySinkImpl {
    fun OnUpdated(pprekey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f77c993u, 0xd2b1u, 0x446eu, 0x853e5912efc8a286uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f77c993u, 0xd2b1u, 0x446eu, 0x853e5912efc8a286uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPreservedKeyNotifySinkImpl).OnUpdated(a0) } },
            ))
        }
    }
}

private fun abiITfProperty_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3)

private fun abiITfProperty_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfProperty_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfProperty_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfProperty(ptr: COpaquePointer) : ITfReadOnlyProperty(ptr) {
    fun FindRange(ec: UInt, pRange: CPointer<*>?, ppRange: CPointer<*>?, aPos: Int): Int = checkHresult(abiITfProperty_7(ptr, ec, pRange, ppRange, aPos))
    fun FindRange(ec: UInt, pRange: CValuesRef<*>?, ppRange: CValuesRef<*>?, aPos: Int): Int = memScoped { FindRange(ec, pRange?.getPointer(this), ppRange?.getPointer(this), aPos) }
    fun SetValueStore(ec: UInt, pRange: CPointer<*>?, pPropStore: CPointer<*>?): Int = checkHresult(abiITfProperty_8(ptr, ec, pRange, pPropStore))
    fun SetValueStore(ec: UInt, pRange: CValuesRef<*>?, pPropStore: CValuesRef<*>?): Int = memScoped { SetValueStore(ec, pRange?.getPointer(this), pPropStore?.getPointer(this)) }
    fun SetValue(ec: UInt, pRange: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiITfProperty_9(ptr, ec, pRange, pvarValue))
    fun SetValue(ec: UInt, pRange: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { SetValue(ec, pRange?.getPointer(this), pvarValue?.getPointer(this)) }
    fun Clear(ec: UInt, pRange: CPointer<*>?): Int = checkHresult(abiITfProperty_10(ptr, ec, pRange))
    fun Clear(ec: UInt, pRange: CValuesRef<*>?): Int = memScoped { Clear(ec, pRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2449660u, 0x9542u, 0x11d2u, 0xbf4600105a2799b5uL)
    }
}

interface ITfPropertyImpl : ITfReadOnlyPropertyImpl {
    fun FindRange(ec: UInt, pRange: COpaquePointer?, ppRange: COpaquePointer?, aPos: Int): Int
    fun SetValueStore(ec: UInt, pRange: COpaquePointer?, pPropStore: COpaquePointer?): Int
    fun SetValue(ec: UInt, pRange: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun Clear(ec: UInt, pRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2449660u, 0x9542u, 0x11d2u, 0xbf4600105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2449660u, 0x9542u, 0x11d2u, 0xbf4600105a2799b5uL), guidOf(0x17d49a3du, 0xf8b8u, 0x4b2fu, 0xb25452319dd64c53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).EnumRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).GetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).GetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfPropertyImpl).FindRange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).SetValueStore(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).SetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfPropertyImpl).Clear(a0, a1) } },
            ))
        }
    }
}

private fun abiITfPropertyStore_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfPropertyStore_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfPropertyStore_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfPropertyStore_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfPropertyStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfPropertyStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfPropertyStore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfPropertyStore_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfPropertyStore_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfPropertyStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(pguid: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_3(ptr, pguid))
    fun GetType(pguid: CValuesRef<*>?): Int = memScoped { GetType(pguid?.getPointer(this)) }
    fun GetDataType(pdwReserved: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_4(ptr, pdwReserved))
    fun GetDataType(pdwReserved: CValuesRef<*>?): Int = memScoped { GetDataType(pdwReserved?.getPointer(this)) }
    fun GetData(pvarValue: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_5(ptr, pvarValue))
    fun GetData(pvarValue: CValuesRef<*>?): Int = memScoped { GetData(pvarValue?.getPointer(this)) }
    fun OnTextUpdated(dwFlags: UInt, pRangeNew: CPointer<*>?, pfAccept: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_6(ptr, dwFlags, pRangeNew, pfAccept))
    fun OnTextUpdated(dwFlags: UInt, pRangeNew: CValuesRef<*>?, pfAccept: CValuesRef<*>?): Int = memScoped { OnTextUpdated(dwFlags, pRangeNew?.getPointer(this), pfAccept?.getPointer(this)) }
    fun Shrink(pRangeNew: CPointer<*>?, pfFree: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_7(ptr, pRangeNew, pfFree))
    fun Shrink(pRangeNew: CValuesRef<*>?, pfFree: CValuesRef<*>?): Int = memScoped { Shrink(pRangeNew?.getPointer(this), pfFree?.getPointer(this)) }
    fun Divide(pRangeThis: CPointer<*>?, pRangeNew: CPointer<*>?, ppPropStore: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_8(ptr, pRangeThis, pRangeNew, ppPropStore))
    fun Divide(pRangeThis: CValuesRef<*>?, pRangeNew: CValuesRef<*>?, ppPropStore: CValuesRef<*>?): Int = memScoped { Divide(pRangeThis?.getPointer(this), pRangeNew?.getPointer(this), ppPropStore?.getPointer(this)) }
    fun Clone(pPropStore: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_9(ptr, pPropStore))
    fun Clone(pPropStore: CValuesRef<*>?): Int = memScoped { Clone(pPropStore?.getPointer(this)) }
    fun GetPropertyRangeCreator(pclsid: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_10(ptr, pclsid))
    fun GetPropertyRangeCreator(pclsid: CValuesRef<*>?): Int = memScoped { GetPropertyRangeCreator(pclsid?.getPointer(this)) }
    fun Serialize(pStream: CPointer<*>?, pcb: CPointer<*>?): Int = checkHresult(abiITfPropertyStore_11(ptr, pStream, pcb))
    fun Serialize(pStream: CValuesRef<*>?, pcb: CValuesRef<*>?): Int = memScoped { Serialize(pStream?.getPointer(this), pcb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6834b120u, 0x88cbu, 0x11d2u, 0xbf4500105a2799b5uL)
    }
}

interface ITfPropertyStoreImpl {
    fun GetType(pguid: COpaquePointer?): Int
    fun GetDataType(pdwReserved: COpaquePointer?): Int
    fun GetData(pvarValue: COpaquePointer?): Int
    fun OnTextUpdated(dwFlags: UInt, pRangeNew: COpaquePointer?, pfAccept: COpaquePointer?): Int
    fun Shrink(pRangeNew: COpaquePointer?, pfFree: COpaquePointer?): Int
    fun Divide(pRangeThis: COpaquePointer?, pRangeNew: COpaquePointer?, ppPropStore: COpaquePointer?): Int
    fun Clone(pPropStore: COpaquePointer?): Int
    fun GetPropertyRangeCreator(pclsid: COpaquePointer?): Int
    fun Serialize(pStream: COpaquePointer?, pcb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6834b120u, 0x88cbu, 0x11d2u, 0xbf4500105a2799b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6834b120u, 0x88cbu, 0x11d2u, 0xbf4500105a2799b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).GetDataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).GetData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).OnTextUpdated(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).Shrink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).Divide(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).GetPropertyRangeCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfPropertyStoreImpl).Serialize(a0, a1) } },
            ))
        }
    }
}

private fun abiITfQueryEmbedded_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITfQueryEmbedded(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryInsertEmbedded(pguidService: CPointer<*>?, pFormatEtc: CPointer<*>?, pfInsertable: CPointer<*>?): Int = checkHresult(abiITfQueryEmbedded_3(ptr, pguidService, pFormatEtc, pfInsertable))
    fun QueryInsertEmbedded(pguidService: CValuesRef<*>?, pFormatEtc: CValuesRef<*>?, pfInsertable: CValuesRef<*>?): Int = memScoped { QueryInsertEmbedded(pguidService?.getPointer(this), pFormatEtc?.getPointer(this), pfInsertable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfab9bdbu, 0xd250u, 0x4169u, 0x84e56be118fdd7a8uL)
    }
}

interface ITfQueryEmbeddedImpl {
    fun QueryInsertEmbedded(pguidService: COpaquePointer?, pFormatEtc: COpaquePointer?, pfInsertable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfab9bdbu, 0xd250u, 0x4169u, 0x84e56be118fdd7a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfab9bdbu, 0xd250u, 0x4169u, 0x84e56be118fdd7a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfQueryEmbeddedImpl).QueryInsertEmbedded(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfRange_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiITfRange_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3)

private fun abiITfRange_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfRange_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiITfRange_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITfRange_8(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiITfRange_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiITfRange_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiITfRange_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiITfRange_12(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiITfRange_13(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiITfRange_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfRange_15(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiITfRange_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

private fun abiITfRange_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

private fun abiITfRange_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

private fun abiITfRange_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

private fun abiITfRange_20(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITfRange_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfRange_22(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

private fun abiITfRange_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfRange_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfRange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetText(ec: UInt, dwFlags: UInt, pchText: CPointer<*>?, cchMax: UInt, pcch: CPointer<*>?): Int = checkHresult(abiITfRange_3(ptr, ec, dwFlags, pchText, cchMax, pcch))
    fun GetText(ec: UInt, dwFlags: UInt, pchText: CValuesRef<*>?, cchMax: UInt, pcch: CValuesRef<*>?): Int = memScoped { GetText(ec, dwFlags, pchText?.getPointer(this), cchMax, pcch?.getPointer(this)) }
    fun SetText(ec: UInt, dwFlags: UInt, pchText: CPointer<*>?, cch: Int): Int = checkHresult(abiITfRange_4(ptr, ec, dwFlags, pchText, cch))
    fun SetText(ec: UInt, dwFlags: UInt, pchText: CValuesRef<*>?, cch: Int): Int = memScoped { SetText(ec, dwFlags, pchText?.getPointer(this), cch) }
    fun GetFormattedText(ec: UInt, ppDataObject: CPointer<*>?): Int = checkHresult(abiITfRange_5(ptr, ec, ppDataObject))
    fun GetFormattedText(ec: UInt, ppDataObject: CValuesRef<*>?): Int = memScoped { GetFormattedText(ec, ppDataObject?.getPointer(this)) }
    fun GetEmbedded(ec: UInt, rguidService: CPointer<*>?, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = checkHresult(abiITfRange_6(ptr, ec, rguidService, riid, ppunk))
    fun GetEmbedded(ec: UInt, rguidService: CValuesRef<*>?, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetEmbedded(ec, rguidService?.getPointer(this), riid?.getPointer(this), ppunk?.getPointer(this)) }
    fun InsertEmbedded(ec: UInt, dwFlags: UInt, pDataObject: CPointer<*>?): Int = checkHresult(abiITfRange_7(ptr, ec, dwFlags, pDataObject))
    fun InsertEmbedded(ec: UInt, dwFlags: UInt, pDataObject: CValuesRef<*>?): Int = memScoped { InsertEmbedded(ec, dwFlags, pDataObject?.getPointer(this)) }
    fun ShiftStart(ec: UInt, cchReq: Int, pcch: CPointer<*>?, pHalt: CPointer<*>?): Int = checkHresult(abiITfRange_8(ptr, ec, cchReq, pcch, pHalt))
    fun ShiftStart(ec: UInt, cchReq: Int, pcch: CValuesRef<*>?, pHalt: CValuesRef<*>?): Int = memScoped { ShiftStart(ec, cchReq, pcch?.getPointer(this), pHalt?.getPointer(this)) }
    fun ShiftEnd(ec: UInt, cchReq: Int, pcch: CPointer<*>?, pHalt: CPointer<*>?): Int = checkHresult(abiITfRange_9(ptr, ec, cchReq, pcch, pHalt))
    fun ShiftEnd(ec: UInt, cchReq: Int, pcch: CValuesRef<*>?, pHalt: CValuesRef<*>?): Int = memScoped { ShiftEnd(ec, cchReq, pcch?.getPointer(this), pHalt?.getPointer(this)) }
    fun ShiftStartToRange(ec: UInt, pRange: CPointer<*>?, aPos: Int): Int = checkHresult(abiITfRange_10(ptr, ec, pRange, aPos))
    fun ShiftStartToRange(ec: UInt, pRange: CValuesRef<*>?, aPos: Int): Int = memScoped { ShiftStartToRange(ec, pRange?.getPointer(this), aPos) }
    fun ShiftEndToRange(ec: UInt, pRange: CPointer<*>?, aPos: Int): Int = checkHresult(abiITfRange_11(ptr, ec, pRange, aPos))
    fun ShiftEndToRange(ec: UInt, pRange: CValuesRef<*>?, aPos: Int): Int = memScoped { ShiftEndToRange(ec, pRange?.getPointer(this), aPos) }
    fun ShiftStartRegion(ec: UInt, dir: Int, pfNoRegion: CPointer<*>?): Int = checkHresult(abiITfRange_12(ptr, ec, dir, pfNoRegion))
    fun ShiftStartRegion(ec: UInt, dir: Int, pfNoRegion: CValuesRef<*>?): Int = memScoped { ShiftStartRegion(ec, dir, pfNoRegion?.getPointer(this)) }
    fun ShiftEndRegion(ec: UInt, dir: Int, pfNoRegion: CPointer<*>?): Int = checkHresult(abiITfRange_13(ptr, ec, dir, pfNoRegion))
    fun ShiftEndRegion(ec: UInt, dir: Int, pfNoRegion: CValuesRef<*>?): Int = memScoped { ShiftEndRegion(ec, dir, pfNoRegion?.getPointer(this)) }
    fun IsEmpty(ec: UInt, pfEmpty: CPointer<*>?): Int = checkHresult(abiITfRange_14(ptr, ec, pfEmpty))
    fun IsEmpty(ec: UInt, pfEmpty: CValuesRef<*>?): Int = memScoped { IsEmpty(ec, pfEmpty?.getPointer(this)) }
    fun Collapse(ec: UInt, aPos: Int): Int = checkHresult(abiITfRange_15(ptr, ec, aPos))
    fun IsEqualStart(ec: UInt, pWith: CPointer<*>?, aPos: Int, pfEqual: CPointer<*>?): Int = checkHresult(abiITfRange_16(ptr, ec, pWith, aPos, pfEqual))
    fun IsEqualStart(ec: UInt, pWith: CValuesRef<*>?, aPos: Int, pfEqual: CValuesRef<*>?): Int = memScoped { IsEqualStart(ec, pWith?.getPointer(this), aPos, pfEqual?.getPointer(this)) }
    fun IsEqualEnd(ec: UInt, pWith: CPointer<*>?, aPos: Int, pfEqual: CPointer<*>?): Int = checkHresult(abiITfRange_17(ptr, ec, pWith, aPos, pfEqual))
    fun IsEqualEnd(ec: UInt, pWith: CValuesRef<*>?, aPos: Int, pfEqual: CValuesRef<*>?): Int = memScoped { IsEqualEnd(ec, pWith?.getPointer(this), aPos, pfEqual?.getPointer(this)) }
    fun CompareStart(ec: UInt, pWith: CPointer<*>?, aPos: Int, plResult: CPointer<*>?): Int = checkHresult(abiITfRange_18(ptr, ec, pWith, aPos, plResult))
    fun CompareStart(ec: UInt, pWith: CValuesRef<*>?, aPos: Int, plResult: CValuesRef<*>?): Int = memScoped { CompareStart(ec, pWith?.getPointer(this), aPos, plResult?.getPointer(this)) }
    fun CompareEnd(ec: UInt, pWith: CPointer<*>?, aPos: Int, plResult: CPointer<*>?): Int = checkHresult(abiITfRange_19(ptr, ec, pWith, aPos, plResult))
    fun CompareEnd(ec: UInt, pWith: CValuesRef<*>?, aPos: Int, plResult: CValuesRef<*>?): Int = memScoped { CompareEnd(ec, pWith?.getPointer(this), aPos, plResult?.getPointer(this)) }
    fun AdjustForInsert(ec: UInt, cchInsert: UInt, pfInsertOk: CPointer<*>?): Int = checkHresult(abiITfRange_20(ptr, ec, cchInsert, pfInsertOk))
    fun AdjustForInsert(ec: UInt, cchInsert: UInt, pfInsertOk: CValuesRef<*>?): Int = memScoped { AdjustForInsert(ec, cchInsert, pfInsertOk?.getPointer(this)) }
    fun GetGravity(pgStart: CPointer<*>?, pgEnd: CPointer<*>?): Int = checkHresult(abiITfRange_21(ptr, pgStart, pgEnd))
    fun GetGravity(pgStart: CValuesRef<*>?, pgEnd: CValuesRef<*>?): Int = memScoped { GetGravity(pgStart?.getPointer(this), pgEnd?.getPointer(this)) }
    fun SetGravity(ec: UInt, gStart: Int, gEnd: Int): Int = checkHresult(abiITfRange_22(ptr, ec, gStart, gEnd))
    fun Clone(ppClone: CPointer<*>?): Int = checkHresult(abiITfRange_23(ptr, ppClone))
    fun Clone(ppClone: CValuesRef<*>?): Int = memScoped { Clone(ppClone?.getPointer(this)) }
    fun GetContext(ppContext: CPointer<*>?): Int = checkHresult(abiITfRange_24(ptr, ppContext))
    fun GetContext(ppContext: CValuesRef<*>?): Int = memScoped { GetContext(ppContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7ffu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfRangeImpl {
    fun GetText(ec: UInt, dwFlags: UInt, pchText: COpaquePointer?, cchMax: UInt, pcch: COpaquePointer?): Int
    fun SetText(ec: UInt, dwFlags: UInt, pchText: COpaquePointer?, cch: Int): Int
    fun GetFormattedText(ec: UInt, ppDataObject: COpaquePointer?): Int
    fun GetEmbedded(ec: UInt, rguidService: COpaquePointer?, riid: COpaquePointer?, ppunk: COpaquePointer?): Int
    fun InsertEmbedded(ec: UInt, dwFlags: UInt, pDataObject: COpaquePointer?): Int
    fun ShiftStart(ec: UInt, cchReq: Int, pcch: COpaquePointer?, pHalt: COpaquePointer?): Int
    fun ShiftEnd(ec: UInt, cchReq: Int, pcch: COpaquePointer?, pHalt: COpaquePointer?): Int
    fun ShiftStartToRange(ec: UInt, pRange: COpaquePointer?, aPos: Int): Int
    fun ShiftEndToRange(ec: UInt, pRange: COpaquePointer?, aPos: Int): Int
    fun ShiftStartRegion(ec: UInt, dir: Int, pfNoRegion: COpaquePointer?): Int
    fun ShiftEndRegion(ec: UInt, dir: Int, pfNoRegion: COpaquePointer?): Int
    fun IsEmpty(ec: UInt, pfEmpty: COpaquePointer?): Int
    fun Collapse(ec: UInt, aPos: Int): Int
    fun IsEqualStart(ec: UInt, pWith: COpaquePointer?, aPos: Int, pfEqual: COpaquePointer?): Int
    fun IsEqualEnd(ec: UInt, pWith: COpaquePointer?, aPos: Int, pfEqual: COpaquePointer?): Int
    fun CompareStart(ec: UInt, pWith: COpaquePointer?, aPos: Int, plResult: COpaquePointer?): Int
    fun CompareEnd(ec: UInt, pWith: COpaquePointer?, aPos: Int, plResult: COpaquePointer?): Int
    fun AdjustForInsert(ec: UInt, cchInsert: UInt, pfInsertOk: COpaquePointer?): Int
    fun GetGravity(pgStart: COpaquePointer?, pgEnd: COpaquePointer?): Int
    fun SetGravity(ec: UInt, gStart: Int, gEnd: Int): Int
    fun Clone(ppClone: COpaquePointer?): Int
    fun GetContext(ppContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7ffu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e7ffu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfRangeImpl).SetText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).GetFormattedText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).GetEmbedded(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).InsertEmbedded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).ShiftStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).ShiftEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfRangeImpl).ShiftStartToRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfRangeImpl).ShiftEndToRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).ShiftStartRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).ShiftEndRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).IsEmpty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ITfRangeImpl).Collapse(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).IsEqualStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).IsEqualEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).CompareStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).CompareEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).AdjustForInsert(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).GetGravity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int -> implemented(self) { (it as ITfRangeImpl).SetGravity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfRangeImpl).GetContext(a0) } },
            ))
        }
    }
}

private fun abiITfRangeACP_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfRangeACP_26(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class ITfRangeACP(ptr: COpaquePointer) : ITfRange(ptr) {
    fun GetExtent(pacpAnchor: CPointer<*>?, pcch: CPointer<*>?): Int = checkHresult(abiITfRangeACP_25(ptr, pacpAnchor, pcch))
    fun GetExtent(pacpAnchor: CValuesRef<*>?, pcch: CValuesRef<*>?): Int = memScoped { GetExtent(pacpAnchor?.getPointer(this), pcch?.getPointer(this)) }
    fun SetExtent(acpAnchor: Int, cch: Int): Int = checkHresult(abiITfRangeACP_26(ptr, acpAnchor, cch))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57a6296u, 0x29bu, 0x4154u, 0xb79a0d461d4ea94cuL)
    }
}

interface ITfRangeACPImpl : ITfRangeImpl {
    fun GetExtent(pacpAnchor: COpaquePointer?, pcch: COpaquePointer?): Int
    fun SetExtent(acpAnchor: Int, cch: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57a6296u, 0x29bu, 0x4154u, 0xb79a0d461d4ea94cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57a6296u, 0x29bu, 0x4154u, 0xb79a0d461d4ea94cuL), guidOf(0xaa80e7ffu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ITfRangeACPImpl).SetText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).GetFormattedText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).GetEmbedded(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).InsertEmbedded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).ShiftStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).ShiftEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfRangeACPImpl).ShiftStartToRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITfRangeACPImpl).ShiftEndToRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).ShiftStartRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).ShiftEndRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).IsEmpty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ITfRangeACPImpl).Collapse(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).IsEqualStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).IsEqualEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).CompareStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).CompareEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).AdjustForInsert(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).GetGravity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int -> implemented(self) { (it as ITfRangeACPImpl).SetGravity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).GetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeACPImpl).GetExtent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITfRangeACPImpl).SetExtent(a0, a1) } },
            ))
        }
    }
}

private fun abiITfRangeBackup_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfRangeBackup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Restore(ec: UInt, pRange: CPointer<*>?): Int = checkHresult(abiITfRangeBackup_3(ptr, ec, pRange))
    fun Restore(ec: UInt, pRange: CValuesRef<*>?): Int = memScoped { Restore(ec, pRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x463a506du, 0x6992u, 0x49d2u, 0x9b8893d55e70bb16uL)
    }
}

interface ITfRangeBackupImpl {
    fun Restore(ec: UInt, pRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x463a506du, 0x6992u, 0x49d2u, 0x9b8893d55e70bb16uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x463a506du, 0x6992u, 0x49d2u, 0x9b8893d55e70bb16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfRangeBackupImpl).Restore(a0, a1) } },
            ))
        }
    }
}

private fun abiITfReadOnlyProperty_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReadOnlyProperty_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfReadOnlyProperty_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfReadOnlyProperty_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfReadOnlyProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(pguid: CPointer<*>?): Int = checkHresult(abiITfReadOnlyProperty_3(ptr, pguid))
    fun GetType(pguid: CValuesRef<*>?): Int = memScoped { GetType(pguid?.getPointer(this)) }
    fun EnumRanges(ec: UInt, ppEnum: CPointer<*>?, pTargetRange: CPointer<*>?): Int = checkHresult(abiITfReadOnlyProperty_4(ptr, ec, ppEnum, pTargetRange))
    fun EnumRanges(ec: UInt, ppEnum: CValuesRef<*>?, pTargetRange: CValuesRef<*>?): Int = memScoped { EnumRanges(ec, ppEnum?.getPointer(this), pTargetRange?.getPointer(this)) }
    fun GetValue(ec: UInt, pRange: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiITfReadOnlyProperty_5(ptr, ec, pRange, pvarValue))
    fun GetValue(ec: UInt, pRange: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { GetValue(ec, pRange?.getPointer(this), pvarValue?.getPointer(this)) }
    fun GetContext(ppContext: CPointer<*>?): Int = checkHresult(abiITfReadOnlyProperty_6(ptr, ppContext))
    fun GetContext(ppContext: CValuesRef<*>?): Int = memScoped { GetContext(ppContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d49a3du, 0xf8b8u, 0x4b2fu, 0xb25452319dd64c53uL)
    }
}

interface ITfReadOnlyPropertyImpl {
    fun GetType(pguid: COpaquePointer?): Int
    fun EnumRanges(ec: UInt, ppEnum: COpaquePointer?, pTargetRange: COpaquePointer?): Int
    fun GetValue(ec: UInt, pRange: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun GetContext(ppContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d49a3du, 0xf8b8u, 0x4b2fu, 0xb25452319dd64c53uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17d49a3du, 0xf8b8u, 0x4b2fu, 0xb25452319dd64c53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadOnlyPropertyImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfReadOnlyPropertyImpl).EnumRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfReadOnlyPropertyImpl).GetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadOnlyPropertyImpl).GetContext(a0) } },
            ))
        }
    }
}

private fun abiITfReadingInformationUIElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReadingInformationUIElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReadingInformationUIElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReadingInformationUIElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReadingInformationUIElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReadingInformationUIElement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfReadingInformationUIElement(ptr: COpaquePointer) : ITfUIElement(ptr) {
    fun GetUpdatedFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiITfReadingInformationUIElement_7(ptr, pdwFlags))
    fun GetUpdatedFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetUpdatedFlags(pdwFlags?.getPointer(this)) }
    fun GetContext(ppic: CPointer<*>?): Int = checkHresult(abiITfReadingInformationUIElement_8(ptr, ppic))
    fun GetContext(ppic: CValuesRef<*>?): Int = memScoped { GetContext(ppic?.getPointer(this)) }
    fun GetString(pstr: CPointer<*>?): Int = checkHresult(abiITfReadingInformationUIElement_9(ptr, pstr))
    fun GetString(pstr: CValuesRef<*>?): Int = memScoped { GetString(pstr?.getPointer(this)) }
    fun GetMaxReadingStringLength(pcchMax: CPointer<*>?): Int = checkHresult(abiITfReadingInformationUIElement_10(ptr, pcchMax))
    fun GetMaxReadingStringLength(pcchMax: CValuesRef<*>?): Int = memScoped { GetMaxReadingStringLength(pcchMax?.getPointer(this)) }
    fun GetErrorIndex(pErrorIndex: CPointer<*>?): Int = checkHresult(abiITfReadingInformationUIElement_11(ptr, pErrorIndex))
    fun GetErrorIndex(pErrorIndex: CValuesRef<*>?): Int = memScoped { GetErrorIndex(pErrorIndex?.getPointer(this)) }
    fun IsVerticalOrderPreferred(pfVertical: CPointer<*>?): Int = checkHresult(abiITfReadingInformationUIElement_12(ptr, pfVertical))
    fun IsVerticalOrderPreferred(pfVertical: CValuesRef<*>?): Int = memScoped { IsVerticalOrderPreferred(pfVertical?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea139u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)
    }
}

interface ITfReadingInformationUIElementImpl : ITfUIElementImpl {
    fun GetUpdatedFlags(pdwFlags: COpaquePointer?): Int
    fun GetContext(ppic: COpaquePointer?): Int
    fun GetString(pstr: COpaquePointer?): Int
    fun GetMaxReadingStringLength(pcchMax: COpaquePointer?): Int
    fun GetErrorIndex(pErrorIndex: COpaquePointer?): Int
    fun IsVerticalOrderPreferred(pfVertical: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea139u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea1ea139u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL), guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfReadingInformationUIElementImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).IsShown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetUpdatedFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetMaxReadingStringLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).GetErrorIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReadingInformationUIElementImpl).IsVerticalOrderPreferred(a0) } },
            ))
        }
    }
}

private fun abiITfReverseConversion_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITfReverseConversion(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoReverseConversion(lpstr: CPointer<*>?, ppList: CPointer<*>?): Int = checkHresult(abiITfReverseConversion_3(ptr, lpstr, ppList))
    fun DoReverseConversion(lpstr: CValuesRef<*>?, ppList: CValuesRef<*>?): Int = memScoped { DoReverseConversion(lpstr?.getPointer(this), ppList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa415e162u, 0x157du, 0x417du, 0x8a8c0ab26c7d2781uL)
    }
}

interface ITfReverseConversionImpl {
    fun DoReverseConversion(lpstr: COpaquePointer?, ppList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa415e162u, 0x157du, 0x417du, 0x8a8c0ab26c7d2781uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa415e162u, 0x157du, 0x417du, 0x8a8c0ab26c7d2781uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfReverseConversionImpl).DoReverseConversion(a0, a1) } },
            ))
        }
    }
}

private fun abiITfReverseConversionList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfReverseConversionList_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfReverseConversionList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLength(puIndex: CPointer<*>?): Int = checkHresult(abiITfReverseConversionList_3(ptr, puIndex))
    fun GetLength(puIndex: CValuesRef<*>?): Int = memScoped { GetLength(puIndex?.getPointer(this)) }
    fun GetString(uIndex: UInt, pbstr: CPointer<*>?): Int = checkHresult(abiITfReverseConversionList_4(ptr, uIndex, pbstr))
    fun GetString(uIndex: UInt, pbstr: CValuesRef<*>?): Int = memScoped { GetString(uIndex, pbstr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x151d69f0u, 0x86f4u, 0x4674u, 0xb72156911e797f47uL)
    }
}

interface ITfReverseConversionListImpl {
    fun GetLength(puIndex: COpaquePointer?): Int
    fun GetString(uIndex: UInt, pbstr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x151d69f0u, 0x86f4u, 0x4674u, 0xb72156911e797f47uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x151d69f0u, 0x86f4u, 0x4674u, 0xb72156911e797f47uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfReverseConversionListImpl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfReverseConversionListImpl).GetString(a0, a1) } },
            ))
        }
    }
}

private fun abiITfReverseConversionMgr_3(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

open class ITfReverseConversionMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetReverseConversion(langid: UShort, guidProfile: CPointer<*>?, dwflag: UInt, ppReverseConversion: CPointer<*>?): Int = checkHresult(abiITfReverseConversionMgr_3(ptr, langid, guidProfile, dwflag, ppReverseConversion))
    fun GetReverseConversion(langid: UShort, guidProfile: CValuesRef<*>?, dwflag: UInt, ppReverseConversion: CValuesRef<*>?): Int = memScoped { GetReverseConversion(langid, guidProfile?.getPointer(this), dwflag, ppReverseConversion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb643c236u, 0xc493u, 0x41b6u, 0xabb3692412775cc4uL)
    }
}

interface ITfReverseConversionMgrImpl {
    fun GetReverseConversion(langid: UShort, guidProfile: COpaquePointer?, dwflag: UInt, ppReverseConversion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb643c236u, 0xc493u, 0x41b6u, 0xabb3692412775cc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb643c236u, 0xc493u, 0x41b6u, 0xabb3692412775cc4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITfReverseConversionMgrImpl).GetReverseConversion(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITfSource_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfSource_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseSink(riid: CPointer<*>?, punk: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiITfSource_3(ptr, riid, punk, pdwCookie))
    fun AdviseSink(riid: CValuesRef<*>?, punk: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AdviseSink(riid?.getPointer(this), punk?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnadviseSink(dwCookie: UInt): Int = checkHresult(abiITfSource_4(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ea48a35u, 0x60aeu, 0x446fu, 0x8fd6e6a8d82459f7uL)
    }
}

interface ITfSourceImpl {
    fun AdviseSink(riid: COpaquePointer?, punk: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun UnadviseSink(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ea48a35u, 0x60aeu, 0x446fu, 0x8fd6e6a8d82459f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ea48a35u, 0x60aeu, 0x446fu, 0x8fd6e6a8d82459f7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfSourceImpl).AdviseSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfSourceImpl).UnadviseSink(a0) } },
            ))
        }
    }
}

private fun abiITfSourceSingle_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITfSourceSingle_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITfSourceSingle(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseSingleSink(tid: UInt, riid: CPointer<*>?, punk: CPointer<*>?): Int = checkHresult(abiITfSourceSingle_3(ptr, tid, riid, punk))
    fun AdviseSingleSink(tid: UInt, riid: CValuesRef<*>?, punk: CValuesRef<*>?): Int = memScoped { AdviseSingleSink(tid, riid?.getPointer(this), punk?.getPointer(this)) }
    fun UnadviseSingleSink(tid: UInt, riid: CPointer<*>?): Int = checkHresult(abiITfSourceSingle_4(ptr, tid, riid))
    fun UnadviseSingleSink(tid: UInt, riid: CValuesRef<*>?): Int = memScoped { UnadviseSingleSink(tid, riid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73131f9cu, 0x56a9u, 0x49ddu, 0xb0eed046633f7528uL)
    }
}

interface ITfSourceSingleImpl {
    fun AdviseSingleSink(tid: UInt, riid: COpaquePointer?, punk: COpaquePointer?): Int
    fun UnadviseSingleSink(tid: UInt, riid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73131f9cu, 0x56a9u, 0x49ddu, 0xb0eed046633f7528uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73131f9cu, 0x56a9u, 0x49ddu, 0xb0eed046633f7528uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfSourceSingleImpl).AdviseSingleSink(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfSourceSingleImpl).UnadviseSingleSink(a0, a1) } },
            ))
        }
    }
}

private fun abiITfSpeechUIServer_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfSpeechUIServer_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITfSpeechUIServer_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

open class ITfSpeechUIServer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(): Int = checkHresult(abiITfSpeechUIServer_3(ptr))
    fun ShowUI(fShow: Int): Int = checkHresult(abiITfSpeechUIServer_4(ptr, fShow))
    fun UpdateBalloon(style: Int, pch: CPointer<*>?, cch: UInt): Int = checkHresult(abiITfSpeechUIServer_5(ptr, style, pch, cch))
    fun UpdateBalloon(style: Int, pch: CValuesRef<*>?, cch: UInt): Int = memScoped { UpdateBalloon(style, pch?.getPointer(this), cch) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90e9a944u, 0x9244u, 0x489fu, 0xa78fde67afc013a7uL)
    }
}

interface ITfSpeechUIServerImpl {
    fun Initialize(): Int
    fun ShowUI(fShow: Int): Int
    fun UpdateBalloon(style: Int, pch: COpaquePointer?, cch: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90e9a944u, 0x9244u, 0x489fu, 0xa78fde67afc013a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90e9a944u, 0x9244u, 0x489fu, 0xa78fde67afc013a7uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfSpeechUIServerImpl).Initialize() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfSpeechUIServerImpl).ShowUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ITfSpeechUIServerImpl).UpdateBalloon(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfStatusSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ITfStatusSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStatusChange(pic: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfStatusSink_3(ptr, pic, dwFlags))
    fun OnStatusChange(pic: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { OnStatusChange(pic?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b7d8d73u, 0xb267u, 0x4f69u, 0xb32e1ca321ce4f45uL)
    }
}

interface ITfStatusSinkImpl {
    fun OnStatusChange(pic: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b7d8d73u, 0xb267u, 0x4f69u, 0xb32e1ca321ce4f45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b7d8d73u, 0xb267u, 0x4f69u, 0xb32e1ca321ce4f45uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfStatusSinkImpl).OnStatusChange(a0, a1) } },
            ))
        }
    }
}

private fun abiITfSystemDeviceTypeLangBarItem_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfSystemDeviceTypeLangBarItem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfSystemDeviceTypeLangBarItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIconMode(dwFlags: UInt): Int = checkHresult(abiITfSystemDeviceTypeLangBarItem_3(ptr, dwFlags))
    fun GetIconMode(pdwFlags: CPointer<*>?): Int = checkHresult(abiITfSystemDeviceTypeLangBarItem_4(ptr, pdwFlags))
    fun GetIconMode(pdwFlags: CValuesRef<*>?): Int = memScoped { GetIconMode(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45672eb9u, 0x9059u, 0x46a2u, 0x838d4530355f6a77uL)
    }
}

interface ITfSystemDeviceTypeLangBarItemImpl {
    fun SetIconMode(dwFlags: UInt): Int
    fun GetIconMode(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45672eb9u, 0x9059u, 0x46a2u, 0x838d4530355f6a77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45672eb9u, 0x9059u, 0x46a2u, 0x838d4530355f6a77uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfSystemDeviceTypeLangBarItemImpl).SetIconMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfSystemDeviceTypeLangBarItemImpl).GetIconMode(a0) } },
            ))
        }
    }
}

private fun abiITfSystemLangBarItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfSystemLangBarItem_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ITfSystemLangBarItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIcon(hIcon: CPointer<*>?): Int = checkHresult(abiITfSystemLangBarItem_3(ptr, hIcon))
    fun SetIcon(hIcon: CValuesRef<*>?): Int = memScoped { SetIcon(hIcon?.getPointer(this)) }
    fun SetTooltipString(pchToolTip: CPointer<*>?, cch: UInt): Int = checkHresult(abiITfSystemLangBarItem_4(ptr, pchToolTip, cch))
    fun SetTooltipString(pchToolTip: CValuesRef<*>?, cch: UInt): Int = memScoped { SetTooltipString(pchToolTip?.getPointer(this), cch) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e13e9ecu, 0x6b33u, 0x4d4au, 0xb5eb8a92f029f356uL)
    }
}

interface ITfSystemLangBarItemImpl {
    fun SetIcon(hIcon: COpaquePointer?): Int
    fun SetTooltipString(pchToolTip: COpaquePointer?, cch: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e13e9ecu, 0x6b33u, 0x4d4au, 0xb5eb8a92f029f356uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e13e9ecu, 0x6b33u, 0x4d4au, 0xb5eb8a92f029f356uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfSystemLangBarItemImpl).SetIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfSystemLangBarItemImpl).SetTooltipString(a0, a1) } },
            ))
        }
    }
}

private fun abiITfSystemLangBarItemSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfSystemLangBarItemSink_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfSystemLangBarItemSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitMenu(pMenu: CPointer<*>?): Int = checkHresult(abiITfSystemLangBarItemSink_3(ptr, pMenu))
    fun InitMenu(pMenu: CValuesRef<*>?): Int = memScoped { InitMenu(pMenu?.getPointer(this)) }
    fun OnMenuSelect(wID: UInt): Int = checkHresult(abiITfSystemLangBarItemSink_4(ptr, wID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1449d9abu, 0x13cfu, 0x4687u, 0xaa3e8d8b18574396uL)
    }
}

interface ITfSystemLangBarItemSinkImpl {
    fun InitMenu(pMenu: COpaquePointer?): Int
    fun OnMenuSelect(wID: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1449d9abu, 0x13cfu, 0x4687u, 0xaa3e8d8b18574396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1449d9abu, 0x13cfu, 0x4687u, 0xaa3e8d8b18574396uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfSystemLangBarItemSinkImpl).InitMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfSystemLangBarItemSinkImpl).OnMenuSelect(a0) } },
            ))
        }
    }
}

private fun abiITfSystemLangBarItemText_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITfSystemLangBarItemText_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfSystemLangBarItemText(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetItemText(pch: CPointer<*>?, cch: UInt): Int = checkHresult(abiITfSystemLangBarItemText_3(ptr, pch, cch))
    fun SetItemText(pch: CValuesRef<*>?, cch: UInt): Int = memScoped { SetItemText(pch?.getPointer(this), cch) }
    fun GetItemText(pbstrText: CPointer<*>?): Int = checkHresult(abiITfSystemLangBarItemText_4(ptr, pbstrText))
    fun GetItemText(pbstrText: CValuesRef<*>?): Int = memScoped { GetItemText(pbstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c4ce0e5u, 0xba49u, 0x4b52u, 0xac6b3b397b4f701fuL)
    }
}

interface ITfSystemLangBarItemTextImpl {
    fun SetItemText(pch: COpaquePointer?, cch: UInt): Int
    fun GetItemText(pbstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c4ce0e5u, 0xba49u, 0x4b52u, 0xac6b3b397b4f701fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c4ce0e5u, 0xba49u, 0x4b52u, 0xac6b3b397b4f701fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfSystemLangBarItemTextImpl).SetItemText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfSystemLangBarItemTextImpl).GetItemText(a0) } },
            ))
        }
    }
}

private fun abiITfTextEditSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ITfTextEditSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnEndEdit(pic: CPointer<*>?, ecReadOnly: UInt, pEditRecord: CPointer<*>?): Int = checkHresult(abiITfTextEditSink_3(ptr, pic, ecReadOnly, pEditRecord))
    fun OnEndEdit(pic: CValuesRef<*>?, ecReadOnly: UInt, pEditRecord: CValuesRef<*>?): Int = memScoped { OnEndEdit(pic?.getPointer(this), ecReadOnly, pEditRecord?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8127d409u, 0xccd3u, 0x4683u, 0x967ab43d5b482bf7uL)
    }
}

interface ITfTextEditSinkImpl {
    fun OnEndEdit(pic: COpaquePointer?, ecReadOnly: UInt, pEditRecord: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8127d409u, 0xccd3u, 0x4683u, 0x967ab43d5b482bf7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8127d409u, 0xccd3u, 0x4683u, 0x967ab43d5b482bf7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITfTextEditSinkImpl).OnEndEdit(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfTextInputProcessor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITfTextInputProcessor_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfTextInputProcessor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(ptim: CPointer<*>?, tid: UInt): Int = checkHresult(abiITfTextInputProcessor_3(ptr, ptim, tid))
    fun Activate(ptim: CValuesRef<*>?, tid: UInt): Int = memScoped { Activate(ptim?.getPointer(this), tid) }
    fun Deactivate(): Int = checkHresult(abiITfTextInputProcessor_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f7u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfTextInputProcessorImpl {
    fun Activate(ptim: COpaquePointer?, tid: UInt): Int
    fun Deactivate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e7f7u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e7f7u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfTextInputProcessorImpl).Activate(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfTextInputProcessorImpl).Deactivate() } },
            ))
        }
    }
}

private fun abiITfTextInputProcessorEx_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ITfTextInputProcessorEx(ptr: COpaquePointer) : ITfTextInputProcessor(ptr) {
    fun ActivateEx(ptim: CPointer<*>?, tid: UInt, dwFlags: UInt): Int = checkHresult(abiITfTextInputProcessorEx_5(ptr, ptim, tid, dwFlags))
    fun ActivateEx(ptim: CValuesRef<*>?, tid: UInt, dwFlags: UInt): Int = memScoped { ActivateEx(ptim?.getPointer(this), tid, dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e4e2102u, 0xf9cdu, 0x433du, 0xb496303ce03a6507uL)
    }
}

interface ITfTextInputProcessorExImpl : ITfTextInputProcessorImpl {
    fun ActivateEx(ptim: COpaquePointer?, tid: UInt, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e4e2102u, 0xf9cdu, 0x433du, 0xb496303ce03a6507uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e4e2102u, 0xf9cdu, 0x433du, 0xb496303ce03a6507uL), guidOf(0xaa80e7f7u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfTextInputProcessorExImpl).Activate(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfTextInputProcessorExImpl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ITfTextInputProcessorExImpl).ActivateEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfTextLayoutSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class ITfTextLayoutSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLayoutChange(pic: CPointer<*>?, lcode: Int, pView: CPointer<*>?): Int = checkHresult(abiITfTextLayoutSink_3(ptr, pic, lcode, pView))
    fun OnLayoutChange(pic: CValuesRef<*>?, lcode: Int, pView: CValuesRef<*>?): Int = memScoped { OnLayoutChange(pic?.getPointer(this), lcode, pView?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2af2d06au, 0xdd5bu, 0x4927u, 0xa0b454f19c91fadeuL)
    }
}

interface ITfTextLayoutSinkImpl {
    fun OnLayoutChange(pic: COpaquePointer?, lcode: Int, pView: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2af2d06au, 0xdd5bu, 0x4927u, 0xa0b454f19c91fadeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2af2d06au, 0xdd5bu, 0x4927u, 0xa0b454f19c91fadeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITfTextLayoutSinkImpl).OnLayoutChange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITfThreadFocusSink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfThreadFocusSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfThreadFocusSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSetThreadFocus(): Int = checkHresult(abiITfThreadFocusSink_3(ptr))
    fun OnKillThreadFocus(): Int = checkHresult(abiITfThreadFocusSink_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0f1db0cu, 0x3a20u, 0x405cu, 0xa30396b6010a885fuL)
    }
}

interface ITfThreadFocusSinkImpl {
    fun OnSetThreadFocus(): Int
    fun OnKillThreadFocus(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0f1db0cu, 0x3a20u, 0x405cu, 0xa30396b6010a885fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0f1db0cu, 0x3a20u, 0x405cu, 0xa30396b6010a885fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadFocusSinkImpl).OnSetThreadFocus() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadFocusSinkImpl).OnKillThreadFocus() } },
            ))
        }
    }
}

private fun abiITfThreadMgr_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfThreadMgr_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfThreadMgr_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfThreadMgr_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfThreadMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(ptid: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_3(ptr, ptid))
    fun Activate(ptid: CValuesRef<*>?): Int = memScoped { Activate(ptid?.getPointer(this)) }
    fun Deactivate(): Int = checkHresult(abiITfThreadMgr_4(ptr))
    fun CreateDocumentMgr(ppdim: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_5(ptr, ppdim))
    fun CreateDocumentMgr(ppdim: CValuesRef<*>?): Int = memScoped { CreateDocumentMgr(ppdim?.getPointer(this)) }
    fun EnumDocumentMgrs(ppEnum: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_6(ptr, ppEnum))
    fun EnumDocumentMgrs(ppEnum: CValuesRef<*>?): Int = memScoped { EnumDocumentMgrs(ppEnum?.getPointer(this)) }
    fun GetFocus(ppdimFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_7(ptr, ppdimFocus))
    fun GetFocus(ppdimFocus: CValuesRef<*>?): Int = memScoped { GetFocus(ppdimFocus?.getPointer(this)) }
    fun SetFocus(pdimFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_8(ptr, pdimFocus))
    fun SetFocus(pdimFocus: CValuesRef<*>?): Int = memScoped { SetFocus(pdimFocus?.getPointer(this)) }
    fun AssociateFocus(hwnd: CPointer<*>?, pdimNew: CPointer<*>?, ppdimPrev: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_9(ptr, hwnd, pdimNew, ppdimPrev))
    fun AssociateFocus(hwnd: CValuesRef<*>?, pdimNew: CValuesRef<*>?, ppdimPrev: CValuesRef<*>?): Int = memScoped { AssociateFocus(hwnd?.getPointer(this), pdimNew?.getPointer(this), ppdimPrev?.getPointer(this)) }
    fun IsThreadFocus(pfThreadFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_10(ptr, pfThreadFocus))
    fun IsThreadFocus(pfThreadFocus: CValuesRef<*>?): Int = memScoped { IsThreadFocus(pfThreadFocus?.getPointer(this)) }
    fun GetFunctionProvider(clsid: CPointer<*>?, ppFuncProv: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_11(ptr, clsid, ppFuncProv))
    fun GetFunctionProvider(clsid: CValuesRef<*>?, ppFuncProv: CValuesRef<*>?): Int = memScoped { GetFunctionProvider(clsid?.getPointer(this), ppFuncProv?.getPointer(this)) }
    fun EnumFunctionProviders(ppEnum: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_12(ptr, ppEnum))
    fun EnumFunctionProviders(ppEnum: CValuesRef<*>?): Int = memScoped { EnumFunctionProviders(ppEnum?.getPointer(this)) }
    fun GetGlobalCompartment(ppCompMgr: CPointer<*>?): Int = checkHresult(abiITfThreadMgr_13(ptr, ppCompMgr))
    fun GetGlobalCompartment(ppCompMgr: CValuesRef<*>?): Int = memScoped { GetGlobalCompartment(ppCompMgr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e801u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfThreadMgrImpl {
    fun Activate(ptid: COpaquePointer?): Int
    fun Deactivate(): Int
    fun CreateDocumentMgr(ppdim: COpaquePointer?): Int
    fun EnumDocumentMgrs(ppEnum: COpaquePointer?): Int
    fun GetFocus(ppdimFocus: COpaquePointer?): Int
    fun SetFocus(pdimFocus: COpaquePointer?): Int
    fun AssociateFocus(hwnd: COpaquePointer?, pdimNew: COpaquePointer?, ppdimPrev: COpaquePointer?): Int
    fun IsThreadFocus(pfThreadFocus: COpaquePointer?): Int
    fun GetFunctionProvider(clsid: COpaquePointer?, ppFuncProv: COpaquePointer?): Int
    fun EnumFunctionProviders(ppEnum: COpaquePointer?): Int
    fun GetGlobalCompartment(ppCompMgr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e801u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e801u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).CreateDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).EnumDocumentMgrs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).GetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).SetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).AssociateFocus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).IsThreadFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).GetFunctionProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).EnumFunctionProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrImpl).GetGlobalCompartment(a0) } },
            ))
        }
    }
}

private fun abiITfThreadMgr2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfThreadMgr2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfThreadMgr2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITfThreadMgr2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgr2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITfThreadMgr2_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITfThreadMgr2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(ptid: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_3(ptr, ptid))
    fun Activate(ptid: CValuesRef<*>?): Int = memScoped { Activate(ptid?.getPointer(this)) }
    fun Deactivate(): Int = checkHresult(abiITfThreadMgr2_4(ptr))
    fun CreateDocumentMgr(ppdim: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_5(ptr, ppdim))
    fun CreateDocumentMgr(ppdim: CValuesRef<*>?): Int = memScoped { CreateDocumentMgr(ppdim?.getPointer(this)) }
    fun EnumDocumentMgrs(ppEnum: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_6(ptr, ppEnum))
    fun EnumDocumentMgrs(ppEnum: CValuesRef<*>?): Int = memScoped { EnumDocumentMgrs(ppEnum?.getPointer(this)) }
    fun GetFocus(ppdimFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_7(ptr, ppdimFocus))
    fun GetFocus(ppdimFocus: CValuesRef<*>?): Int = memScoped { GetFocus(ppdimFocus?.getPointer(this)) }
    fun SetFocus(pdimFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_8(ptr, pdimFocus))
    fun SetFocus(pdimFocus: CValuesRef<*>?): Int = memScoped { SetFocus(pdimFocus?.getPointer(this)) }
    fun IsThreadFocus(pfThreadFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_9(ptr, pfThreadFocus))
    fun IsThreadFocus(pfThreadFocus: CValuesRef<*>?): Int = memScoped { IsThreadFocus(pfThreadFocus?.getPointer(this)) }
    fun GetFunctionProvider(clsid: CPointer<*>?, ppFuncProv: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_10(ptr, clsid, ppFuncProv))
    fun GetFunctionProvider(clsid: CValuesRef<*>?, ppFuncProv: CValuesRef<*>?): Int = memScoped { GetFunctionProvider(clsid?.getPointer(this), ppFuncProv?.getPointer(this)) }
    fun EnumFunctionProviders(ppEnum: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_11(ptr, ppEnum))
    fun EnumFunctionProviders(ppEnum: CValuesRef<*>?): Int = memScoped { EnumFunctionProviders(ppEnum?.getPointer(this)) }
    fun GetGlobalCompartment(ppCompMgr: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_12(ptr, ppCompMgr))
    fun GetGlobalCompartment(ppCompMgr: CValuesRef<*>?): Int = memScoped { GetGlobalCompartment(ppCompMgr?.getPointer(this)) }
    fun ActivateEx(ptid: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfThreadMgr2_13(ptr, ptid, dwFlags))
    fun ActivateEx(ptid: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ActivateEx(ptid?.getPointer(this), dwFlags) }
    fun GetActiveFlags(lpdwFlags: CPointer<*>?): Int = checkHresult(abiITfThreadMgr2_14(ptr, lpdwFlags))
    fun GetActiveFlags(lpdwFlags: CValuesRef<*>?): Int = memScoped { GetActiveFlags(lpdwFlags?.getPointer(this)) }
    fun SuspendKeystrokeHandling(): Int = checkHresult(abiITfThreadMgr2_15(ptr))
    fun ResumeKeystrokeHandling(): Int = checkHresult(abiITfThreadMgr2_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab198efu, 0x6477u, 0x4ee8u, 0x88126780edb82d5euL)
    }
}

interface ITfThreadMgr2Impl {
    fun Activate(ptid: COpaquePointer?): Int
    fun Deactivate(): Int
    fun CreateDocumentMgr(ppdim: COpaquePointer?): Int
    fun EnumDocumentMgrs(ppEnum: COpaquePointer?): Int
    fun GetFocus(ppdimFocus: COpaquePointer?): Int
    fun SetFocus(pdimFocus: COpaquePointer?): Int
    fun IsThreadFocus(pfThreadFocus: COpaquePointer?): Int
    fun GetFunctionProvider(clsid: COpaquePointer?, ppFuncProv: COpaquePointer?): Int
    fun EnumFunctionProviders(ppEnum: COpaquePointer?): Int
    fun GetGlobalCompartment(ppCompMgr: COpaquePointer?): Int
    fun ActivateEx(ptid: COpaquePointer?, dwFlags: UInt): Int
    fun GetActiveFlags(lpdwFlags: COpaquePointer?): Int
    fun SuspendKeystrokeHandling(): Int
    fun ResumeKeystrokeHandling(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab198efu, 0x6477u, 0x4ee8u, 0x88126780edb82d5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab198efu, 0x6477u, 0x4ee8u, 0x88126780edb82d5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).Activate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).CreateDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).EnumDocumentMgrs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).GetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).SetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).IsThreadFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).GetFunctionProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).EnumFunctionProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).GetGlobalCompartment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfThreadMgr2Impl).ActivateEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).GetActiveFlags(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).SuspendKeystrokeHandling() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadMgr2Impl).ResumeKeystrokeHandling() } },
            ))
        }
    }
}

private fun abiITfThreadMgrEventSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgrEventSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgrEventSink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITfThreadMgrEventSink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfThreadMgrEventSink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfThreadMgrEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnInitDocumentMgr(pdim: CPointer<*>?): Int = checkHresult(abiITfThreadMgrEventSink_3(ptr, pdim))
    fun OnInitDocumentMgr(pdim: CValuesRef<*>?): Int = memScoped { OnInitDocumentMgr(pdim?.getPointer(this)) }
    fun OnUninitDocumentMgr(pdim: CPointer<*>?): Int = checkHresult(abiITfThreadMgrEventSink_4(ptr, pdim))
    fun OnUninitDocumentMgr(pdim: CValuesRef<*>?): Int = memScoped { OnUninitDocumentMgr(pdim?.getPointer(this)) }
    fun OnSetFocus(pdimFocus: CPointer<*>?, pdimPrevFocus: CPointer<*>?): Int = checkHresult(abiITfThreadMgrEventSink_5(ptr, pdimFocus, pdimPrevFocus))
    fun OnSetFocus(pdimFocus: CValuesRef<*>?, pdimPrevFocus: CValuesRef<*>?): Int = memScoped { OnSetFocus(pdimFocus?.getPointer(this), pdimPrevFocus?.getPointer(this)) }
    fun OnPushContext(pic: CPointer<*>?): Int = checkHresult(abiITfThreadMgrEventSink_6(ptr, pic))
    fun OnPushContext(pic: CValuesRef<*>?): Int = memScoped { OnPushContext(pic?.getPointer(this)) }
    fun OnPopContext(pic: CPointer<*>?): Int = checkHresult(abiITfThreadMgrEventSink_7(ptr, pic))
    fun OnPopContext(pic: CValuesRef<*>?): Int = memScoped { OnPopContext(pic?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e80eu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)
    }
}

interface ITfThreadMgrEventSinkImpl {
    fun OnInitDocumentMgr(pdim: COpaquePointer?): Int
    fun OnUninitDocumentMgr(pdim: COpaquePointer?): Int
    fun OnSetFocus(pdimFocus: COpaquePointer?, pdimPrevFocus: COpaquePointer?): Int
    fun OnPushContext(pic: COpaquePointer?): Int
    fun OnPopContext(pic: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa80e80eu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa80e80eu, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrEventSinkImpl).OnInitDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrEventSinkImpl).OnUninitDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrEventSinkImpl).OnSetFocus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrEventSinkImpl).OnPushContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrEventSinkImpl).OnPopContext(a0) } },
            ))
        }
    }
}

private fun abiITfThreadMgrEx_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITfThreadMgrEx_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfThreadMgrEx(ptr: COpaquePointer) : ITfThreadMgr(ptr) {
    fun ActivateEx(ptid: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiITfThreadMgrEx_14(ptr, ptid, dwFlags))
    fun ActivateEx(ptid: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ActivateEx(ptid?.getPointer(this), dwFlags) }
    fun GetActiveFlags(lpdwFlags: CPointer<*>?): Int = checkHresult(abiITfThreadMgrEx_15(ptr, lpdwFlags))
    fun GetActiveFlags(lpdwFlags: CValuesRef<*>?): Int = memScoped { GetActiveFlags(lpdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e90ade3u, 0x7594u, 0x4cb0u, 0xbb5869628f5f458cuL)
    }
}

interface ITfThreadMgrExImpl : ITfThreadMgrImpl {
    fun ActivateEx(ptid: COpaquePointer?, dwFlags: UInt): Int
    fun GetActiveFlags(lpdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e90ade3u, 0x7594u, 0x4cb0u, 0xbb5869628f5f458cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e90ade3u, 0x7594u, 0x4cb0u, 0xbb5869628f5f458cuL), guidOf(0xaa80e801u, 0x2021u, 0x11d2u, 0x93e00060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).CreateDocumentMgr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).EnumDocumentMgrs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).GetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).SetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).AssociateFocus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).IsThreadFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).GetFunctionProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).EnumFunctionProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).GetGlobalCompartment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITfThreadMgrExImpl).ActivateEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfThreadMgrExImpl).GetActiveFlags(a0) } },
            ))
        }
    }
}

private fun abiITfToolTipUIElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfToolTipUIElement(ptr: COpaquePointer) : ITfUIElement(ptr) {
    fun GetString(pstr: CPointer<*>?): Int = checkHresult(abiITfToolTipUIElement_7(ptr, pstr))
    fun GetString(pstr: CValuesRef<*>?): Int = memScoped { GetString(pstr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52b18b5cu, 0x555du, 0x46b2u, 0xb00afa680144fbdbuL)
    }
}

interface ITfToolTipUIElementImpl : ITfUIElementImpl {
    fun GetString(pstr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52b18b5cu, 0x555du, 0x46b2u, 0xb00afa680144fbdbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52b18b5cu, 0x555du, 0x46b2u, 0xb00afa680144fbdbuL), guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfToolTipUIElementImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfToolTipUIElementImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfToolTipUIElementImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfToolTipUIElementImpl).IsShown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfToolTipUIElementImpl).GetString(a0) } },
            ))
        }
    }
}

private fun abiITfTransitoryExtensionSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

open class ITfTransitoryExtensionSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTransitoryExtensionUpdated(pic: CPointer<*>?, ecReadOnly: UInt, pResultRange: CPointer<*>?, pCompositionRange: CPointer<*>?, pfDeleteResultRange: CPointer<*>?): Int = checkHresult(abiITfTransitoryExtensionSink_3(ptr, pic, ecReadOnly, pResultRange, pCompositionRange, pfDeleteResultRange))
    fun OnTransitoryExtensionUpdated(pic: CValuesRef<*>?, ecReadOnly: UInt, pResultRange: CValuesRef<*>?, pCompositionRange: CValuesRef<*>?, pfDeleteResultRange: CValuesRef<*>?): Int = memScoped { OnTransitoryExtensionUpdated(pic?.getPointer(this), ecReadOnly, pResultRange?.getPointer(this), pCompositionRange?.getPointer(this), pfDeleteResultRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa615096fu, 0x1c57u, 0x4813u, 0x8a1555ee6e5a839cuL)
    }
}

interface ITfTransitoryExtensionSinkImpl {
    fun OnTransitoryExtensionUpdated(pic: COpaquePointer?, ecReadOnly: UInt, pResultRange: COpaquePointer?, pCompositionRange: COpaquePointer?, pfDeleteResultRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa615096fu, 0x1c57u, 0x4813u, 0x8a1555ee6e5a839cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa615096fu, 0x1c57u, 0x4813u, 0x8a1555ee6e5a839cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITfTransitoryExtensionSinkImpl).OnTransitoryExtensionUpdated(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiITfTransitoryExtensionUIElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfTransitoryExtensionUIElement(ptr: COpaquePointer) : ITfUIElement(ptr) {
    fun GetDocumentMgr(ppdim: CPointer<*>?): Int = checkHresult(abiITfTransitoryExtensionUIElement_7(ptr, ppdim))
    fun GetDocumentMgr(ppdim: CValuesRef<*>?): Int = memScoped { GetDocumentMgr(ppdim?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x858f956au, 0x972fu, 0x42a2u, 0xa2f20321e1abe209uL)
    }
}

interface ITfTransitoryExtensionUIElementImpl : ITfUIElementImpl {
    fun GetDocumentMgr(ppdim: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x858f956au, 0x972fu, 0x42a2u, 0xa2f20321e1abe209uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x858f956au, 0x972fu, 0x42a2u, 0xa2f20321e1abe209uL), guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfTransitoryExtensionUIElementImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfTransitoryExtensionUIElementImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfTransitoryExtensionUIElementImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfTransitoryExtensionUIElementImpl).IsShown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfTransitoryExtensionUIElementImpl).GetDocumentMgr(a0) } },
            ))
        }
    }
}

private fun abiITfUIElement_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfUIElement_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITfUIElement_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITfUIElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfUIElement(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDescription(pbstrDescription: CPointer<*>?): Int = checkHresult(abiITfUIElement_3(ptr, pbstrDescription))
    fun GetDescription(pbstrDescription: CValuesRef<*>?): Int = memScoped { GetDescription(pbstrDescription?.getPointer(this)) }
    fun GetGUID(pguid: CPointer<*>?): Int = checkHresult(abiITfUIElement_4(ptr, pguid))
    fun GetGUID(pguid: CValuesRef<*>?): Int = memScoped { GetGUID(pguid?.getPointer(this)) }
    fun Show(bShow: Int): Int = checkHresult(abiITfUIElement_5(ptr, bShow))
    fun IsShown(pbShow: CPointer<*>?): Int = checkHresult(abiITfUIElement_6(ptr, pbShow))
    fun IsShown(pbShow: CValuesRef<*>?): Int = memScoped { IsShown(pbShow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)
    }
}

interface ITfUIElementImpl {
    fun GetDescription(pbstrDescription: COpaquePointer?): Int
    fun GetGUID(pguid: COpaquePointer?): Int
    fun Show(bShow: Int): Int
    fun IsShown(pbShow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea1ea137u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfUIElementImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfUIElementImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITfUIElementImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfUIElementImpl).IsShown(a0) } },
            ))
        }
    }
}

private fun abiITfUIElementMgr_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITfUIElementMgr_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfUIElementMgr_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfUIElementMgr_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfUIElementMgr_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITfUIElementMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginUIElement(pElement: CPointer<*>?, pbShow: CPointer<*>?, pdwUIElementId: CPointer<*>?): Int = checkHresult(abiITfUIElementMgr_3(ptr, pElement, pbShow, pdwUIElementId))
    fun BeginUIElement(pElement: CValuesRef<*>?, pbShow: CValuesRef<*>?, pdwUIElementId: CValuesRef<*>?): Int = memScoped { BeginUIElement(pElement?.getPointer(this), pbShow?.getPointer(this), pdwUIElementId?.getPointer(this)) }
    fun UpdateUIElement(dwUIElementId: UInt): Int = checkHresult(abiITfUIElementMgr_4(ptr, dwUIElementId))
    fun EndUIElement(dwUIElementId: UInt): Int = checkHresult(abiITfUIElementMgr_5(ptr, dwUIElementId))
    fun GetUIElement(dwUIELementId: UInt, ppElement: CPointer<*>?): Int = checkHresult(abiITfUIElementMgr_6(ptr, dwUIELementId, ppElement))
    fun GetUIElement(dwUIELementId: UInt, ppElement: CValuesRef<*>?): Int = memScoped { GetUIElement(dwUIELementId, ppElement?.getPointer(this)) }
    fun EnumUIElements(ppEnum: CPointer<*>?): Int = checkHresult(abiITfUIElementMgr_7(ptr, ppEnum))
    fun EnumUIElements(ppEnum: CValuesRef<*>?): Int = memScoped { EnumUIElements(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea135u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)
    }
}

interface ITfUIElementMgrImpl {
    fun BeginUIElement(pElement: COpaquePointer?, pbShow: COpaquePointer?, pdwUIElementId: COpaquePointer?): Int
    fun UpdateUIElement(dwUIElementId: UInt): Int
    fun EndUIElement(dwUIElementId: UInt): Int
    fun GetUIElement(dwUIELementId: UInt, ppElement: COpaquePointer?): Int
    fun EnumUIElements(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea135u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea1ea135u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITfUIElementMgrImpl).BeginUIElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfUIElementMgrImpl).UpdateUIElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfUIElementMgrImpl).EndUIElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfUIElementMgrImpl).GetUIElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITfUIElementMgrImpl).EnumUIElements(a0) } },
            ))
        }
    }
}

private fun abiITfUIElementSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITfUIElementSink_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITfUIElementSink_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITfUIElementSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginUIElement(dwUIElementId: UInt, pbShow: CPointer<*>?): Int = checkHresult(abiITfUIElementSink_3(ptr, dwUIElementId, pbShow))
    fun BeginUIElement(dwUIElementId: UInt, pbShow: CValuesRef<*>?): Int = memScoped { BeginUIElement(dwUIElementId, pbShow?.getPointer(this)) }
    fun UpdateUIElement(dwUIElementId: UInt): Int = checkHresult(abiITfUIElementSink_4(ptr, dwUIElementId))
    fun EndUIElement(dwUIElementId: UInt): Int = checkHresult(abiITfUIElementSink_5(ptr, dwUIElementId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea136u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)
    }
}

interface ITfUIElementSinkImpl {
    fun BeginUIElement(dwUIElementId: UInt, pbShow: COpaquePointer?): Int
    fun UpdateUIElement(dwUIElementId: UInt): Int
    fun EndUIElement(dwUIElementId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea1ea136u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea1ea136u, 0x19dfu, 0x11d7u, 0xa6d200065b84435cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITfUIElementSinkImpl).BeginUIElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfUIElementSinkImpl).UpdateUIElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITfUIElementSinkImpl).EndUIElement(a0) } },
            ))
        }
    }
}

private fun abiIUIManagerEventSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIManagerEventSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIManagerEventSink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIManagerEventSink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIManagerEventSink_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIManagerEventSink_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIManagerEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnWindowOpening(prcBounds: CPointer<*>?): Int = checkHresult(abiIUIManagerEventSink_3(ptr, prcBounds))
    fun OnWindowOpening(prcBounds: CValuesRef<*>?): Int = memScoped { OnWindowOpening(prcBounds?.getPointer(this)) }
    fun OnWindowOpened(prcBounds: CPointer<*>?): Int = checkHresult(abiIUIManagerEventSink_4(ptr, prcBounds))
    fun OnWindowOpened(prcBounds: CValuesRef<*>?): Int = memScoped { OnWindowOpened(prcBounds?.getPointer(this)) }
    fun OnWindowUpdating(prcUpdatedBounds: CPointer<*>?): Int = checkHresult(abiIUIManagerEventSink_5(ptr, prcUpdatedBounds))
    fun OnWindowUpdating(prcUpdatedBounds: CValuesRef<*>?): Int = memScoped { OnWindowUpdating(prcUpdatedBounds?.getPointer(this)) }
    fun OnWindowUpdated(prcUpdatedBounds: CPointer<*>?): Int = checkHresult(abiIUIManagerEventSink_6(ptr, prcUpdatedBounds))
    fun OnWindowUpdated(prcUpdatedBounds: CValuesRef<*>?): Int = memScoped { OnWindowUpdated(prcUpdatedBounds?.getPointer(this)) }
    fun OnWindowClosing(): Int = checkHresult(abiIUIManagerEventSink_7(ptr))
    fun OnWindowClosed(): Int = checkHresult(abiIUIManagerEventSink_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd91d690u, 0xa7e8u, 0x4265u, 0x9b388bb3bbaba7deuL)
    }
}

interface IUIManagerEventSinkImpl {
    fun OnWindowOpening(prcBounds: COpaquePointer?): Int
    fun OnWindowOpened(prcBounds: COpaquePointer?): Int
    fun OnWindowUpdating(prcUpdatedBounds: COpaquePointer?): Int
    fun OnWindowUpdated(prcUpdatedBounds: COpaquePointer?): Int
    fun OnWindowClosing(): Int
    fun OnWindowClosed(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd91d690u, 0xa7e8u, 0x4265u, 0x9b388bb3bbaba7deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd91d690u, 0xa7e8u, 0x4265u, 0x9b388bb3bbaba7deuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIManagerEventSinkImpl).OnWindowOpening(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIManagerEventSinkImpl).OnWindowOpened(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIManagerEventSinkImpl).OnWindowUpdating(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIManagerEventSinkImpl).OnWindowUpdated(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIManagerEventSinkImpl).OnWindowClosing() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIManagerEventSinkImpl).OnWindowClosed() } },
            ))
        }
    }
}

private fun abiIVersionInfo_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVersionInfo_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVersionInfo_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIVersionInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVersionInfo_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IVersionInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSubcomponentCount(ulSub: UInt, ulCount: CPointer<*>?): Int = checkHresult(abiIVersionInfo_3(ptr, ulSub, ulCount))
    fun GetSubcomponentCount(ulSub: UInt, ulCount: CValuesRef<*>?): Int = memScoped { GetSubcomponentCount(ulSub, ulCount?.getPointer(this)) }
    fun GetImplementationID(ulSub: UInt, implid: CPointer<*>?): Int = checkHresult(abiIVersionInfo_4(ptr, ulSub, implid))
    fun GetImplementationID(ulSub: UInt, implid: CValuesRef<*>?): Int = memScoped { GetImplementationID(ulSub, implid?.getPointer(this)) }
    fun GetBuildVersion(ulSub: UInt, pdwMajor: CPointer<*>?, pdwMinor: CPointer<*>?): Int = checkHresult(abiIVersionInfo_5(ptr, ulSub, pdwMajor, pdwMinor))
    fun GetBuildVersion(ulSub: UInt, pdwMajor: CValuesRef<*>?, pdwMinor: CValuesRef<*>?): Int = memScoped { GetBuildVersion(ulSub, pdwMajor?.getPointer(this), pdwMinor?.getPointer(this)) }
    fun GetComponentDescription(ulSub: UInt, pImplStr: CPointer<*>?): Int = checkHresult(abiIVersionInfo_6(ptr, ulSub, pImplStr))
    fun GetComponentDescription(ulSub: UInt, pImplStr: CValuesRef<*>?): Int = memScoped { GetComponentDescription(ulSub, pImplStr?.getPointer(this)) }
    fun GetInstanceDescription(ulSub: UInt, pImplStr: CPointer<*>?): Int = checkHresult(abiIVersionInfo_7(ptr, ulSub, pImplStr))
    fun GetInstanceDescription(ulSub: UInt, pImplStr: CValuesRef<*>?): Int = memScoped { GetInstanceDescription(ulSub, pImplStr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x401518ecu, 0xdb00u, 0x4611u, 0x9b292a0e4b9afa85uL)
    }
}

interface IVersionInfoImpl {
    fun GetSubcomponentCount(ulSub: UInt, ulCount: COpaquePointer?): Int
    fun GetImplementationID(ulSub: UInt, implid: COpaquePointer?): Int
    fun GetBuildVersion(ulSub: UInt, pdwMajor: COpaquePointer?, pdwMinor: COpaquePointer?): Int
    fun GetComponentDescription(ulSub: UInt, pImplStr: COpaquePointer?): Int
    fun GetInstanceDescription(ulSub: UInt, pImplStr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x401518ecu, 0xdb00u, 0x4611u, 0x9b292a0e4b9afa85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x401518ecu, 0xdb00u, 0x4611u, 0x9b292a0e4b9afa85uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVersionInfoImpl).GetSubcomponentCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVersionInfoImpl).GetImplementationID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVersionInfoImpl).GetBuildVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVersionInfoImpl).GetComponentDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVersionInfoImpl).GetInstanceDescription(a0, a1) } },
            ))
        }
    }
}

typealias InputScope = Int

const val IS_DEFAULT: Int = 0

const val IS_URL: Int = 1

const val IS_FILE_FULLFILEPATH: Int = 2

const val IS_FILE_FILENAME: Int = 3

const val IS_EMAIL_USERNAME: Int = 4

const val IS_EMAIL_SMTPEMAILADDRESS: Int = 5

const val IS_LOGINNAME: Int = 6

const val IS_PERSONALNAME_FULLNAME: Int = 7

const val IS_PERSONALNAME_PREFIX: Int = 8

const val IS_PERSONALNAME_GIVENNAME: Int = 9

const val IS_PERSONALNAME_MIDDLENAME: Int = 10

const val IS_PERSONALNAME_SURNAME: Int = 11

const val IS_PERSONALNAME_SUFFIX: Int = 12

const val IS_ADDRESS_FULLPOSTALADDRESS: Int = 13

const val IS_ADDRESS_POSTALCODE: Int = 14

const val IS_ADDRESS_STREET: Int = 15

const val IS_ADDRESS_STATEORPROVINCE: Int = 16

const val IS_ADDRESS_CITY: Int = 17

const val IS_ADDRESS_COUNTRYNAME: Int = 18

const val IS_ADDRESS_COUNTRYSHORTNAME: Int = 19

const val IS_CURRENCY_AMOUNTANDSYMBOL: Int = 20

const val IS_CURRENCY_AMOUNT: Int = 21

const val IS_DATE_FULLDATE: Int = 22

const val IS_DATE_MONTH: Int = 23

const val IS_DATE_DAY: Int = 24

const val IS_DATE_YEAR: Int = 25

const val IS_DATE_MONTHNAME: Int = 26

const val IS_DATE_DAYNAME: Int = 27

const val IS_DIGITS: Int = 28

const val IS_NUMBER: Int = 29

const val IS_ONECHAR: Int = 30

const val IS_PASSWORD: Int = 31

const val IS_TELEPHONE_FULLTELEPHONENUMBER: Int = 32

const val IS_TELEPHONE_COUNTRYCODE: Int = 33

const val IS_TELEPHONE_AREACODE: Int = 34

const val IS_TELEPHONE_LOCALNUMBER: Int = 35

const val IS_TIME_FULLTIME: Int = 36

const val IS_TIME_HOUR: Int = 37

const val IS_TIME_MINORSEC: Int = 38

const val IS_NUMBER_FULLWIDTH: Int = 39

const val IS_ALPHANUMERIC_HALFWIDTH: Int = 40

const val IS_ALPHANUMERIC_FULLWIDTH: Int = 41

const val IS_CURRENCY_CHINESE: Int = 42

const val IS_BOPOMOFO: Int = 43

const val IS_HIRAGANA: Int = 44

const val IS_KATAKANA_HALFWIDTH: Int = 45

const val IS_KATAKANA_FULLWIDTH: Int = 46

const val IS_HANJA: Int = 47

const val IS_HANGUL_HALFWIDTH: Int = 48

const val IS_HANGUL_FULLWIDTH: Int = 49

const val IS_SEARCH: Int = 50

const val IS_FORMULA: Int = 51

const val IS_SEARCH_INCREMENTAL: Int = 52

const val IS_CHINESE_HALFWIDTH: Int = 53

const val IS_CHINESE_FULLWIDTH: Int = 54

const val IS_NATIVE_SCRIPT: Int = 55

const val IS_YOMI: Int = 56

const val IS_TEXT: Int = 57

const val IS_CHAT: Int = 58

const val IS_NAME_OR_PHONENUMBER: Int = 59

const val IS_EMAILNAME_OR_ADDRESS: Int = 60

const val IS_PRIVATE: Int = 61

const val IS_MAPS: Int = 62

const val IS_NUMERIC_PASSWORD: Int = 63

const val IS_NUMERIC_PIN: Int = 64

const val IS_ALPHANUMERIC_PIN: Int = 65

const val IS_ALPHANUMERIC_PIN_SET: Int = 66

const val IS_FORMULA_NUMBER: Int = 67

const val IS_CHAT_WITHOUT_EMOJI: Int = 68

const val IS_PHRASELIST: Int = -1

const val IS_REGULAREXPRESSION: Int = -2

const val IS_SRGS: Int = -3

const val IS_XML: Int = -4

const val IS_ENUMSTRING: Int = -5

typealias LANG_BAR_ITEM_ICON_MODE_FLAGS = UInt

const val TF_DTLBI_NONE: UInt = 0x0u

const val TF_DTLBI_USEPROFILEICON: UInt = 0x1u

val MSAAControl: CValue<GUID> get() = guidOf(0x8cd963fu, 0x7a3eu, 0x4f5cu, 0x9bd8d692bb043c5buL)

typealias TEXT_STORE_CHANGE_FLAGS = UInt

const val TS_TC_NONE: UInt = 0x0u

const val TS_TC_CORRECTION: UInt = 0x1u

typealias TEXT_STORE_LOCK_FLAGS = UInt

const val TS_LF_READ: UInt = 0x2u

const val TS_LF_READWRITE: UInt = 0x6u

typealias TEXT_STORE_TEXT_CHANGE_FLAGS = UInt

const val TS_ST_NONE: UInt = 0x0u

const val TS_ST_CORRECTION: UInt = 0x1u

typealias TF_CONTEXT_EDIT_CONTEXT_FLAGS = UInt

const val TF_ES_ASYNCDONTCARE: UInt = 0x0u

const val TF_ES_SYNC: UInt = 0x1u

const val TF_ES_READ: UInt = 0x2u

const val TF_ES_READWRITE: UInt = 0x6u

const val TF_ES_ASYNC: UInt = 0x8u

typealias TF_DA_ATTR_INFO = Int

const val TF_ATTR_INPUT: Int = 0

const val TF_ATTR_TARGET_CONVERTED: Int = 1

const val TF_ATTR_CONVERTED: Int = 2

const val TF_ATTR_TARGET_NOTCONVERTED: Int = 3

const val TF_ATTR_INPUT_ERROR: Int = 4

const val TF_ATTR_FIXEDCONVERTED: Int = 5

const val TF_ATTR_OTHER: Int = -1

class TF_DA_COLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var nIndex: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var cr: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias TF_DA_COLORTYPE = Int

const val TF_CT_NONE: Int = 0

const val TF_CT_SYSCOLOR: Int = 1

const val TF_CT_COLORREF: Int = 2

typealias TF_DA_LINESTYLE = Int

const val TF_LS_NONE: Int = 0

const val TF_LS_SOLID: Int = 1

const val TF_LS_DOT: Int = 2

const val TF_LS_DASH: Int = 3

const val TF_LS_SQUIGGLE: Int = 4

class TF_DISPLAYATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val crText: TF_DA_COLOR get() = memberAt(0L)
    val crBk: TF_DA_COLOR get() = memberAt(8L)
    var lsStyle: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fBoldLine: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val crLine: TF_DA_COLOR get() = memberAt(24L)
    var bAttr: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class TF_HALTCOND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pHaltRange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var aHaltPos: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class TF_INPUTPROCESSORPROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwProfileType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var langid: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val clsid: GUID get() = memberAt(8L)
    val guidProfile: GUID get() = memberAt(24L)
    val catid: GUID get() = memberAt(40L)
    var hklSubstitute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwCaps: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var hkl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class TF_LANGBARITEMINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    val clsidService: GUID get() = memberAt(0L)
    val guidItem: GUID get() = memberAt(16L)
    var dwStyle: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulSort: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(40L)
}

class TF_LANGUAGEPROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    val clsid: GUID get() = memberAt(0L)
    var langid: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val catid: GUID get() = memberAt(20L)
    var fActive: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val guidProfile: GUID get() = memberAt(40L)
}

class TF_LBBALLOONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var style: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class TF_LMLATTELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var iCost: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var dwFrameStart: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFrameLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    var bstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class TF_PERSISTENT_PROPERTY_HEADER_ACP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val guidType: GUID get() = memberAt(0L)
    var ichStart: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cch: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cb: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwPrivate: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val clsidTIP: GUID get() = memberAt(32L)
}

class TF_PRESERVEDKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uVKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uModifiers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TF_PROPERTYVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val guidId: GUID get() = memberAt(0L)
    val varValue: windows.win32.system.variant.VARIANT get() = memberAt(16L)
}

class TF_SELECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var range: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val style: TF_SELECTIONSTYLE get() = memberAt(8L)
}

class TF_SELECTIONSTYLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ase: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fInterimChar: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias TKBLayoutType = Int

const val TKBLT_UNDEFINED: Int = 0

const val TKBLT_CLASSIC: Int = 1

const val TKBLT_OPTIMIZED: Int = 2

class TS_ATTRVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val idAttr: GUID get() = memberAt(0L)
    var dwOverlapId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val varValue: windows.win32.system.variant.VARIANT get() = memberAt(24L)
}

class TS_RUNINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class TS_SELECTIONSTYLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ase: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fInterimChar: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class TS_SELECTION_ACP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var acpStart: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var acpEnd: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val style: TS_SELECTIONSTYLE get() = memberAt(8L)
}

class TS_SELECTION_ANCHOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var paStart: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var paEnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val style: TS_SELECTIONSTYLE get() = memberAt(16L)
}

class TS_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwDynamicFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStaticFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TS_TEXTCHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var acpStart: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var acpOldEnd: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var acpNewEnd: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias TfActiveSelEnd = Int

const val TF_AE_NONE: Int = 0

const val TF_AE_START: Int = 1

const val TF_AE_END: Int = 2

typealias TfAnchor = Int

const val TF_ANCHOR_START: Int = 0

const val TF_ANCHOR_END: Int = 1

typealias TfCandidateResult = Int

const val CAND_FINALIZED: Int = 0

const val CAND_SELECTED: Int = 1

const val CAND_CANCELED: Int = 2

typealias TfGravity = Int

const val TF_GRAVITY_BACKWARD: Int = 0

const val TF_GRAVITY_FORWARD: Int = 1

typealias TfIntegratableCandidateListSelectionStyle = Int

const val STYLE_ACTIVE_SELECTION: Int = 0

const val STYLE_IMPLIED_SELECTION: Int = 1

typealias TfLBBalloonStyle = Int

const val TF_LB_BALLOON_RECO: Int = 0

const val TF_LB_BALLOON_SHOW: Int = 1

const val TF_LB_BALLOON_MISS: Int = 2

typealias TfLBIClick = Int

const val TF_LBI_CLK_RIGHT: Int = 1

const val TF_LBI_CLK_LEFT: Int = 2

typealias TfLayoutCode = Int

const val TF_LC_CREATE: Int = 0

const val TF_LC_CHANGE: Int = 1

const val TF_LC_DESTROY: Int = 2

typealias TfSapiObject = Int

const val GETIF_RESMGR: Int = 0

const val GETIF_RECOCONTEXT: Int = 1

const val GETIF_RECOGNIZER: Int = 2

const val GETIF_VOICE: Int = 3

const val GETIF_DICTGRAM: Int = 4

const val GETIF_RECOGNIZERNOINIT: Int = 5

typealias TfShiftDir = Int

const val TF_SD_BACKWARD: Int = 0

const val TF_SD_FORWARD: Int = 1

typealias TsActiveSelEnd = Int

const val TS_AE_NONE: Int = 0

const val TS_AE_START: Int = 1

const val TS_AE_END: Int = 2

typealias TsGravity = Int

const val TS_GR_BACKWARD: Int = 0

const val TS_GR_FORWARD: Int = 1

typealias TsLayoutCode = Int

const val TS_LC_CREATE: Int = 0

const val TS_LC_CHANGE: Int = 1

const val TS_LC_DESTROY: Int = 2

typealias TsRunType = Int

const val TS_RT_PLAIN: Int = 0

const val TS_RT_HIDDEN: Int = 1

const val TS_RT_OPAQUE: Int = 2

typealias TsShiftDir = Int

const val TS_SD_BACKWARD: Int = 0

const val TS_SD_FORWARD: Int = 1

